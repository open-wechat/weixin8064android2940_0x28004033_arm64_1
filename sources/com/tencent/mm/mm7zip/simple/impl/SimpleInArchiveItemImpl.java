package com.tencent.mm.mm7zip.simple.impl;

import com.tencent.mm.mm7zip.ExtractOperationResult;
import com.tencent.mm.mm7zip.IInArchive;
import com.tencent.mm.mm7zip.ISequentialOutStream;
import com.tencent.mm.mm7zip.PropID;
import com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem;
import java.util.Date;

/* loaded from: classes11.dex */
public class SimpleInArchiveItemImpl implements ISimpleInArchiveItem {
    private final int index;
    private final SimpleInArchiveImpl simpleInArchiveImpl;

    public SimpleInArchiveItemImpl(SimpleInArchiveImpl simpleInArchiveImpl, int i16) {
        this.simpleInArchiveImpl = simpleInArchiveImpl;
        this.index = i16;
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public ExtractOperationResult extractSlow(ISequentialOutStream iSequentialOutStream) {
        return this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().extractSlow(this.index, iSequentialOutStream);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Integer getAttributes() {
        return (Integer) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.ATTRIBUTES);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Integer getCRC() {
        return (Integer) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.CRC);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public String getComment() {
        return this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getStringProperty(this.index, PropID.COMMENT);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Date getCreationTime() {
        return (Date) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.CREATION_TIME);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public String getGroup() {
        return this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getStringProperty(this.index, PropID.GROUP);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public String getHostOS() {
        return this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getStringProperty(this.index, PropID.HOST_OS);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public int getItemIndex() {
        return this.index;
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Date getLastAccessTime() {
        return (Date) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.LAST_ACCESS_TIME);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Date getLastWriteTime() {
        return (Date) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.LAST_MODIFICATION_TIME);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public String getMethod() {
        return this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getStringProperty(this.index, PropID.METHOD);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Long getPackedSize() {
        return (Long) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.PACKED_SIZE);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public String getPath() {
        return this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getStringProperty(this.index, PropID.PATH);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Integer getPosition() {
        return (Integer) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.POSITION);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Long getSize() {
        return (Long) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.SIZE);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public String getUser() {
        return this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getStringProperty(this.index, PropID.USER);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public Boolean isCommented() {
        return (Boolean) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.COMMENTED);
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public boolean isEncrypted() {
        return ((Boolean) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.ENCRYPTED)).booleanValue();
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public boolean isFolder() {
        return ((Boolean) this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().getProperty(this.index, PropID.IS_FOLDER)).booleanValue();
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem
    public ExtractOperationResult extractSlow(ISequentialOutStream iSequentialOutStream, String str) {
        return this.simpleInArchiveImpl.testAndGetSafeSevenZipInArchive().extractSlow(this.index, iSequentialOutStream, str);
    }

    public SimpleInArchiveItemImpl(IInArchive iInArchive, int i16) {
        this.simpleInArchiveImpl = new SimpleInArchiveImpl(iInArchive);
        this.index = i16;
    }
}
