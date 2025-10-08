package com.tencent.mm.mm7zip.impl;

import com.tencent.mm.mm7zip.ArchiveFormat;
import com.tencent.mm.mm7zip.IOutArchive;
import com.tencent.mm.mm7zip.IOutItemAllFormats;
import com.tencent.mm.mm7zip.SevenZipException;
import java.util.Date;

/* loaded from: classes11.dex */
public final class OutItem implements IOutItemAllFormats {
    private Long dataSize;
    private int index;
    private IOutArchive<?> outArchive;
    private Integer propertyAttributes;
    private Date propertyCreationTime;
    private String propertyGroup;
    private String propertyHardLink;
    private Boolean propertyIsAnti;
    private Boolean propertyIsDir;
    private Date propertyLastAccessTime;
    private Date propertyLastModificationTime;
    private String propertyPath;
    private Integer propertyPosixAttributes;
    private String propertySymLink;
    private String propertyUser;
    private Boolean updateIsNewData;
    private Boolean updateIsNewProperties;
    private Integer updateOldArchiveItemIndex;

    public OutItem(IOutArchive<?> iOutArchive, int i16) {
        this.outArchive = iOutArchive;
        this.index = i16;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public ArchiveFormat getArchiveFormat() {
        return this.outArchive.getArchiveFormat();
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public Long getDataSize() {
        return this.dataSize;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public int getIndex() {
        return this.index;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public IOutArchive<?> getOutArchive() {
        return this.outArchive;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z, com.tencent.mm.mm7zip.IOutItemZip
    public Integer getPropertyAttributes() {
        return this.propertyAttributes;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemZip
    public Date getPropertyCreationTime() {
        return this.propertyCreationTime;
    }

    public String getPropertyGroup() {
        return this.propertyGroup;
    }

    public String getPropertyHardLink() {
        return this.propertyHardLink;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z
    public Boolean getPropertyIsAnti() {
        return this.propertyIsAnti;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z, com.tencent.mm.mm7zip.IOutItemZip
    public Boolean getPropertyIsDir() {
        return this.propertyIsDir;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemZip
    public Date getPropertyLastAccessTime() {
        return this.propertyLastAccessTime;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z, com.tencent.mm.mm7zip.IOutItemZip
    public Date getPropertyLastModificationTime() {
        return this.propertyLastModificationTime;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z, com.tencent.mm.mm7zip.IOutItemZip
    public String getPropertyPath() {
        return this.propertyPath;
    }

    public Integer getPropertyPosixAttributes() {
        return this.propertyPosixAttributes;
    }

    public String getPropertySymLink() {
        return this.propertySymLink;
    }

    public String getPropertyUser() {
        return this.propertyUser;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public Boolean getUpdateIsNewData() {
        return this.updateIsNewData;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public Boolean getUpdateIsNewProperties() {
        return this.updateIsNewProperties;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public Integer getUpdateOldArchiveItemIndex() {
        return this.updateOldArchiveItemIndex;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public void setDataSize(Long l16) {
        this.dataSize = l16;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z, com.tencent.mm.mm7zip.IOutItemZip
    public void setPropertyAttributes(Integer num) {
        this.propertyAttributes = num;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemZip
    public void setPropertyCreationTime(Date date) {
        this.propertyCreationTime = date;
    }

    public void setPropertyGroup(String str) {
        this.propertyGroup = str;
    }

    public void setPropertyHardLink(String str) {
        this.propertyHardLink = str;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z
    public void setPropertyIsAnti(Boolean bool) {
        this.propertyIsAnti = bool;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z, com.tencent.mm.mm7zip.IOutItemZip
    public void setPropertyIsDir(Boolean bool) {
        this.propertyIsDir = bool;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemZip
    public void setPropertyLastAccessTime(Date date) {
        this.propertyLastAccessTime = date;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z, com.tencent.mm.mm7zip.IOutItemZip
    public void setPropertyLastModificationTime(Date date) {
        this.propertyLastModificationTime = date;
    }

    @Override // com.tencent.mm.mm7zip.IOutItem7z, com.tencent.mm.mm7zip.IOutItemZip
    public void setPropertyPath(String str) {
        this.propertyPath = str;
    }

    public void setPropertyPosixAttributes(Integer num) {
        this.propertyPosixAttributes = num;
    }

    public void setPropertySymLink(String str) {
        this.propertySymLink = str;
    }

    public void setPropertyUser(String str) {
        this.propertyUser = str;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public void setUpdateIsNewData(Boolean bool) {
        this.updateIsNewData = bool;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public void setUpdateIsNewProperties(Boolean bool) {
        this.updateIsNewProperties = bool;
    }

    @Override // com.tencent.mm.mm7zip.IOutItemBase
    public void setUpdateOldArchiveItemIndex(Integer num) {
        this.updateOldArchiveItemIndex = num;
    }

    public void verify(boolean z16) throws SevenZipException {
        if (z16) {
            if (this.updateIsNewData == null) {
                throw new SevenZipException("updateIsNewData can't be null");
            }
            if (this.updateIsNewProperties == null) {
                throw new SevenZipException("updateIsNewProperties can't be null");
            }
            Integer num = this.updateOldArchiveItemIndex;
            if (num == null) {
                throw new SevenZipException("updateOldArchiveItemIndex can't be null");
            }
            if (num.intValue() == -1) {
                if (!this.updateIsNewData.booleanValue()) {
                    throw new SevenZipException("updateOldArchiveItemIndex must be provided (updateIsNewData is false)");
                }
                if (!this.updateIsNewProperties.booleanValue()) {
                    throw new SevenZipException("updateOldArchiveItemIndex must be provided (updateIsNewProperties is false)");
                }
            }
            if (this.updateIsNewData.booleanValue() && !this.updateIsNewProperties.booleanValue()) {
                throw new SevenZipException("updateIsNewProperties must be set (updateIsNewData is true)");
            }
        }
    }
}
