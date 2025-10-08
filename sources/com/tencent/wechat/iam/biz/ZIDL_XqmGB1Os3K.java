package com.tencent.wechat.iam.biz;

import bu0.i0;
import bu0.j0;
import bu0.k0;
import bu0.l0;
import bu0.m0;
import bu0.o0;
import bu0.p0;
import bu0.v0;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import rd5.t0;

/* loaded from: classes8.dex */
class ZIDL_XqmGB1Os3K {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202985a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202986b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f202987c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f202988d = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, byte[] bArr, boolean z16) {
        ((q) obj).a((com.tencent.wechat.mm.biz.b) ZidlUtil.mmpbUnSerialize(com.tencent.wechat.mm.biz.b.f203047q, bArr), z16);
    }

    private void ZIDL_BX(Object obj, String str) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_DX(Object obj, byte[] bArr) {
        ((s) obj).a((com.tencent.wechat.mm.biz.b) ZidlUtil.mmpbUnSerialize(com.tencent.wechat.mm.biz.b.f203047q, bArr));
    }

    private void ZIDL_EX(Object obj, boolean z16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_IX(Object obj, int i16) {
        ((t0) t0.f344539d).B(new k0(((l0) ((r) obj)).f17887a, i16));
    }

    private void ZIDL_KX(Object obj, byte[] bArr, boolean z16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_LI(String p06) {
        this.f202985a.size();
        for (Map.Entry entry : this.f202985a.entrySet()) {
            j0 j0Var = (j0) ((p) entry.getValue());
            j0Var.getClass();
            kotlin.jvm.internal.o.g(p06, "p0");
            j0Var.f17873a.getClass();
            ((t0) t0.f344539d).B(new p0(p06));
        }
    }

    private void ZIDL_MI(String p06) {
        this.f202986b.size();
        for (Map.Entry entry : this.f202986b.entrySet()) {
            i0 i0Var = (i0) ((t) entry.getValue());
            i0Var.getClass();
            kotlin.jvm.internal.o.g(p06, "p0");
            i0Var.f17866a.getClass();
            ((t0) t0.f344539d).B(new m0(p06));
            v0.f17958b.d(o0.f17906a);
        }
    }

    private void ZIDL_NI() {
        ConcurrentHashMap concurrentHashMap = this.f202987c;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_OX(Object obj, boolean z16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_QI(boolean z16) {
        ConcurrentHashMap concurrentHashMap = this.f202988d;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public native void ZIDL_AV(long j16, Object obj, boolean z16);

    public native void ZIDL_BV(long j16, Object obj);

    public native String ZIDL_C(long j16);

    public native void ZIDL_DV(long j16, Object obj);

    public native void ZIDL_EV(long j16, Object obj);

    public native void ZIDL_F(long j16);

    public native void ZIDL_G(long j16, int i16);

    public native void ZIDL_H(long j16);

    public native void ZIDL_IV(long j16, Object obj);

    public native void ZIDL_J(long j16, byte[] bArr);

    public native void ZIDL_KV(long j16, Object obj, boolean z16);

    public native void ZIDL_OV(long j16, Object obj);

    public native void ZIDL_P(long j16);

    public native void ZIDL_XqmGB1Os3C(Object obj, String str, String str2);
}
