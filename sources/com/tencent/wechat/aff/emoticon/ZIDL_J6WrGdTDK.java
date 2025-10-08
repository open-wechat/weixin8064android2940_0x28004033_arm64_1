package com.tencent.wechat.aff.emoticon;

import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.u6;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes9.dex */
class ZIDL_J6WrGdTDK {
    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, byte[] bArr) {
        s.e.a(obj);
        ZidlUtil.mmpbMessageJniToJavaOptional(u6.D, bArr);
        throw null;
    }

    public static native void ZIDL_J6WrGdTDD(long j16, String str, String str2);

    public native void ZIDL_AV(long j16, Object obj, String str);

    public native void ZIDL_J6WrGdTDC(Object obj, String str, String str2, Object obj2);
}
