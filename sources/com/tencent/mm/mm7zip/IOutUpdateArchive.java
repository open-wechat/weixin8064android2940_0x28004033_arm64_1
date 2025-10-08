package com.tencent.mm.mm7zip;

import com.tencent.mm.mm7zip.IOutItemBase;

/* loaded from: classes11.dex */
public interface IOutUpdateArchive<T extends IOutItemBase> extends IOutArchiveBase {
    ArchiveFormat getArchiveFormat();

    IInArchive getConnectedInArchive();

    void updateItems(ISequentialOutStream iSequentialOutStream, int i16, IOutCreateCallback<T> iOutCreateCallback);
}
