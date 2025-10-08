package com.tencent.mm.mm7zip;

/* loaded from: classes11.dex */
public interface IArchiveExtractCallback extends IProgress {
    ISequentialOutStream getStream(int i16, ExtractAskMode extractAskMode);

    void prepareOperation(ExtractAskMode extractAskMode);

    void setOperationResult(ExtractOperationResult extractOperationResult);
}
