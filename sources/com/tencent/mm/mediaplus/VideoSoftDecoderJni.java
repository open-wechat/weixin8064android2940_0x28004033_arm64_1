package com.tencent.mm.mediaplus;

import java.nio.ByteBuffer;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/mediaplus/VideoSoftDecoderJni;", "", "mediaplus_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class VideoSoftDecoderJni {
    public static final native int nDecodeSample(long j16, ByteBuffer byteBuffer, int i16);

    public static final native void nDestroy(long j16);

    public static final native int nGetErrCode(long j16);

    public static final native int nGetLineSize(long j16);

    public static final native int nGetOutputBuffer(long j16, ByteBuffer byteBuffer);

    public static final native int nGetOutputBufferSize(long j16);

    public static final native long nInit(String str);
}
