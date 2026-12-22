/*
 * 
 */
package com.researchspace.dataverse.entities;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;
import com.researchspace.dataverse.entities.facade.License;

import lombok.Data;
/** <pre>
Copyright 2016 ResearchSpace

 Licensed under the Apache License, Version 2.0 (the "License");
 you may not use this file except in compliance with the License.
 You may obtain a copy of the License at

     http://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing, software
 distributed under the License is distributed on an "AS IS" BASIS,
 WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 See the License for the specific language governing permissions and
 limitations under the License.
</pre>
*/
@Data
public class DatasetVersion {
	private Long id;
	private String versionState;
	private String productionDate;
	private Date lastUpdateTime;
	private Date createTime;
	private DataSetMetadataBlock metadataBlocks;
	/*
	 * Read from responses but never sent: Dataverse sets the version numbers, and from 6.13 it
	 * rejects a request that includes them.
	 */
	@JsonProperty(access = Access.WRITE_ONLY)
	private int versionNumber;
	@JsonProperty(access = Access.WRITE_ONLY)
	private int versionMinorNumber;
	private License license;
}
