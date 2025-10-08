package com.tencent.ilink;

import com.tencent.wechat.zidl2.ZidlObjHolder2;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_AbazxgAmK {
    private static final AtomicLong taskId = new AtomicLong(0);

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    public native void ZIDL_A(long j16, byte[] bArr);

    public native void ZIDL_AbazxgAmC(Object obj, String str, String str2);

    public native void ZIDL_B(long j16);

    public native byte[] ZIDL_C(long j16);

    public native void ZIDL_D(long j16);

    public native void ZIDL_E(long j16, boolean z16);

    public native void ZIDL_F(long j16, byte[] bArr);

    public native boolean ZIDL_G(long j16);

    public native void ZIDL_H(long j16, byte[] bArr);

    public native void ZIDL_I(long j16, byte[] bArr);

    public native ZidlObjHolder2 ZIDL_J(long j16);

    public native ZidlObjHolder2 ZIDL_K(long j16, String str);

    public native ZidlObjHolder2 ZIDL_L(long j16, String str, long j17);

    public native void ZIDL_M(long j16, int i16);

    public native ZidlObjHolder2 ZIDL_N(long j16);

    public native ZidlObjHolder2 ZIDL_O(long j16);

    public native ZidlObjHolder2 ZIDL_P(long j16, String str, long j17);
}
