package com.tencent.mm.plugin.appbrand.jsruntime;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface v extends u {
    void D(d1 d1Var);

    d1 M();

    int P();

    void a0(int i16, ByteBuffer byteBuffer);

    void bufferStoreBindTo(long j16, long j17);

    void releaseDirectByteBuffer(ByteBuffer byteBuffer);

    boolean supportBufferStoreBindTo();

    ByteBuffer t0(int i16, boolean z16);
}
