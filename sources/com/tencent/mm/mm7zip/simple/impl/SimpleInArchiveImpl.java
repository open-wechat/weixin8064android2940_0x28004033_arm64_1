package com.tencent.mm.mm7zip.simple.impl;

import com.tencent.mm.mm7zip.IInArchive;
import com.tencent.mm.mm7zip.SevenZipException;
import com.tencent.mm.mm7zip.simple.ISimpleInArchive;
import com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem;

/* loaded from: classes11.dex */
public class SimpleInArchiveImpl implements ISimpleInArchive {
    private final IInArchive sevenZipInArchive;
    private boolean wasClosed = false;

    public SimpleInArchiveImpl(IInArchive iInArchive) {
        this.sevenZipInArchive = iInArchive;
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchive
    public void close() {
        this.sevenZipInArchive.close();
        this.wasClosed = true;
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchive
    public ISimpleInArchiveItem getArchiveItem(int i16) throws SevenZipException {
        if (i16 >= 0 && i16 < this.sevenZipInArchive.getNumberOfItems()) {
            return new SimpleInArchiveItemImpl(this, i16);
        }
        throw new SevenZipException("Index " + i16 + " is out of range. Number of items in archive: " + this.sevenZipInArchive.getNumberOfItems());
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchive
    public ISimpleInArchiveItem[] getArchiveItems() {
        int numberOfItems = getNumberOfItems();
        ISimpleInArchiveItem[] iSimpleInArchiveItemArr = new ISimpleInArchiveItem[numberOfItems];
        for (int i16 = 0; i16 < numberOfItems; i16++) {
            iSimpleInArchiveItemArr[i16] = new SimpleInArchiveItemImpl(this, i16);
        }
        return iSimpleInArchiveItemArr;
    }

    @Override // com.tencent.mm.mm7zip.simple.ISimpleInArchive
    public int getNumberOfItems() {
        return testAndGetSafeSevenZipInArchive().getNumberOfItems();
    }

    public IInArchive testAndGetSafeSevenZipInArchive() throws SevenZipException {
        if (this.wasClosed) {
            throw new SevenZipException("Archive was closed");
        }
        return this.sevenZipInArchive;
    }
}
