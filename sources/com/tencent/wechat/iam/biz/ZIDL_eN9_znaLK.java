package com.tencent.wechat.iam.biz;

import com.tencent.wechat.mm.biz.m1;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes9.dex */
class ZIDL_eN9_znaLK {
    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, byte[] bArr) {
        s.e.a(obj);
        ZidlUtil.mmpbMessageJniToJavaOptional(m1.G, bArr);
        throw null;
    }

    private void ZIDL_BX(Object obj, byte[] bArr) {
        s.e.a(obj);
        ZidlUtil.mmpbMessageJniToJavaOptional(m1.G, bArr);
        throw null;
    }

    private void ZIDL_CX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    public native void ZIDL_AV(long j16, Object obj, String str, int i16, boolean z16);

    public native void ZIDL_BV(long j16, Object obj, String str, int i16, boolean z16, byte[] bArr);

    public native void ZIDL_CV(long j16, Object obj, String str, boolean z16);

    public native void ZIDL_eN9_znaLC(Object obj, String str, String str2);
}
