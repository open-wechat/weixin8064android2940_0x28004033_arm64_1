package com.tencent.wechat.mm.brand_service;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
class ZIDL_q1bTCHfwK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f203689a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f203690b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f203691c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f203692d = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj) {
        ((a0) obj).getClass();
    }

    private void ZIDL_HX(Object obj) {
        ((d0) obj).getClass();
    }

    private void ZIDL_II() {
        ConcurrentHashMap concurrentHashMap = this.f203689a;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((vu.h) ((c0) entry.getValue())).getClass();
            m2.j("MicroMsg.BrandEcsNoticeMsgRepository", "onNotiListRead", null);
            vu.i.f386161d.invoke();
        }
    }

    private void ZIDL_KX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_NI(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f203690b;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            b0 b0Var = (b0) entry.getValue();
            ((vu.f) b0Var).getClass();
            m2.j("MicroMsg.BrandEcsNoticeMsgRepository", "onInsertNotiEvent", null);
            vu.i.f386161d.invoke();
        }
    }

    private void ZIDL_PI(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f203691c;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            z zVar = (z) entry.getValue();
            ((vu.e) zVar).getClass();
            m2.j("MicroMsg.BrandEcsNoticeMsgRepository", "onEditNotiEvent", null);
            vu.i.f386161d.invoke();
        }
    }

    private void ZIDL_RI(long j16, String str, long j17) {
        ConcurrentHashMap concurrentHashMap = this.f203692d;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((vu.g) ((y) entry.getValue())).getClass();
            m2.j("MicroMsg.BrandEcsNoticeMsgRepository", "onDeleteNotiEvent", null);
            vu.i.f386161d.invoke();
        }
    }

    public native void ZIDL_AV(long j16, Object obj, byte[] bArr);

    public native byte[] ZIDL_B(long j16, long j17, int i16);

    public native byte[] ZIDL_C(long j16, long j17, int i16);

    public native byte[] ZIDL_D(long j16, long j17);

    public native long ZIDL_E(long j16);

    public native long ZIDL_F(long j16);

    public native byte[] ZIDL_G(long j16);

    public native void ZIDL_HV(long j16, Object obj, long j17);

    public native void ZIDL_J(long j16);

    public native void ZIDL_KV(long j16, Object obj, byte[] bArr);

    public native boolean ZIDL_L(long j16, long j17);

    public native boolean ZIDL_M(long j16, String str);

    public native void ZIDL_O(long j16, byte[] bArr);

    public native void ZIDL_Q(long j16, byte[] bArr);

    public native void ZIDL_S(long j16, long j17, String str, long j18);

    public native boolean ZIDL_T(long j16);

    public native void ZIDL_q1bTCHfwC(Object obj, String str, String str2);
}
