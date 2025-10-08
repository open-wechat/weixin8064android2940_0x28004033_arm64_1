package com.tencent.wechat.aff;

import com.tencent.wechat.aff.NetworkSession;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_SoYkPx9_K {
    private static final AtomicLong taskId = new AtomicLong(0);

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    private void ZIDL_BU(Object obj, long j16, long j17, long j18) {
        ((NetworkSession.C2CUploadProgressCallback) obj).onProgress(j16, j17, j18);
    }

    private void ZIDL_BX(Object obj, long j16, byte[] bArr) {
        ((NetworkSession.C2CUploadCallback) obj).complete(j16, (IlinkC2CUploadResult) ZidlUtil.mmpbUnSerialize(IlinkC2CUploadResult.getDefaultInstance(), bArr));
    }

    private void ZIDL_DU(Object obj, long j16, long j17, long j18) {
        ((NetworkSession.C2CDownloadProgressCallback) obj).onProgress(j16, j17, j18);
    }

    private void ZIDL_DX(Object obj, long j16, byte[] bArr) {
        ((NetworkSession.C2CDownloadCallback) obj).complete(j16, (IlinkC2CDownloadResult) ZidlUtil.mmpbUnSerialize(IlinkC2CDownloadResult.getDefaultInstance(), bArr));
    }

    private void ZIDL_FU(Object obj, long j16, long j17, long j18) {
        ((NetworkSession.C2CDownloadOriginProgressCallback) obj).onProgress(j16, j17, j18);
    }

    private void ZIDL_FX(Object obj, long j16, byte[] bArr) {
        ((NetworkSession.C2CDownloadOriginCallback) obj).complete(j16, (IlinkC2CDownloadOriginResult) ZidlUtil.mmpbUnSerialize(IlinkC2CDownloadOriginResult.getDefaultInstance(), bArr));
    }

    public native long ZIDL_A(long j16);

    public native void ZIDL_BV(long j16, Object obj, Object obj2, long j17, byte[] bArr);

    public native void ZIDL_C(long j16, long j17);

    public native void ZIDL_DV(long j16, Object obj, Object obj2, long j17, byte[] bArr);

    public native void ZIDL_E(long j16, long j17);

    public native void ZIDL_FV(long j16, Object obj, Object obj2, long j17, byte[] bArr, int i16);

    public native void ZIDL_G(long j16, long j17);

    public native void ZIDL_SoYkPx9_C(Object obj, String str, String str2);
}
