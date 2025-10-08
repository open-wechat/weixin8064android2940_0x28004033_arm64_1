package com.tencent.wechat.iam.biz;

import com.tencent.wechat.mm.biz.a3;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import rd5.t0;

/* loaded from: classes9.dex */
class ZIDL_XqmGHCCoK {

    /* renamed from: a */
    public final ConcurrentHashMap f202989a = new ConcurrentHashMap();

    /* renamed from: b */
    public final ConcurrentHashMap f202990b = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, int i16) {
        ((v) obj).complete(i16);
    }

    private void ZIDL_BX(Object obj, String str) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_CX(Object obj, String str) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_GX(Object obj, boolean z16) {
        ah0.v.V(new zj1.f(((zj1.g) ((w) obj)).f445214a, z16));
    }

    private void ZIDL_IX(Object obj, int i16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_JI(byte[] bArr) {
        this.f202989a.size();
        for (Map.Entry entry : this.f202989a.entrySet()) {
            x xVar = (x) entry.getValue();
            a3 a3Var = (a3) ZidlUtil.mmpbUnSerialize(a3.f203029f, bArr);
            ((gk1.g) xVar).getClass();
            ((t0) t0.f344539d).B(new gk1.f(a3Var));
        }
    }

    private void ZIDL_KI(String str) {
        ConcurrentHashMap concurrentHashMap = this.f202990b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public native void ZIDL_AV(long j16, Object obj, int i16);

    public native void ZIDL_BV(long j16, Object obj);

    public native void ZIDL_CV(long j16, Object obj);

    public native void ZIDL_D(long j16, int i16);

    public native void ZIDL_E(long j16, boolean z16);

    public native void ZIDL_F(long j16, String str, int i16);

    public native void ZIDL_GV(long j16, Object obj, int i16);

    public native void ZIDL_H(long j16, int i16, boolean z16);

    public native void ZIDL_IV(long j16, Object obj);

    public native void ZIDL_XqmGHCCoC(Object obj, String str, String str2);
}
