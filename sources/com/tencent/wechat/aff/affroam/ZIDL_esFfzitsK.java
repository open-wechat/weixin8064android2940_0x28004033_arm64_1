package com.tencent.wechat.aff.affroam;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
class ZIDL_esFfzitsK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202368a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202369b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f202370c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f202371d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f202372e = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_HI(byte[] bArr, byte[] bArr2) {
        ConcurrentHashMap concurrentHashMap = this.f202368a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_II(long j16, int i16) {
        ConcurrentHashMap concurrentHashMap = this.f202369b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_JI(long j16, float f16) {
        ConcurrentHashMap concurrentHashMap = this.f202370c;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_KI(long j16) {
        ConcurrentHashMap concurrentHashMap = this.f202371d;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_LI(String str) {
        ConcurrentHashMap concurrentHashMap = this.f202372e;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public native int ZIDL_A(long j16, String str, String str2, String str3, boolean z16);

    public native void ZIDL_B(long j16);

    public native void ZIDL_C(long j16);

    public native void ZIDL_D(long j16, byte[] bArr);

    public native void ZIDL_E(long j16, boolean z16);

    public native void ZIDL_F(long j16, boolean z16);

    public native void ZIDL_G(long j16, boolean z16);

    public native byte[][] ZIDL_M(long j16);

    public native byte[] ZIDL_N(long j16, long j17);

    public native byte[] ZIDL_O(long j16, long j17);

    public native byte[] ZIDL_P(long j16, long j17);

    public native void ZIDL_Q(long j16, long j17, long j18);

    public native void ZIDL_R(long j16, long j17, long j18);

    public native byte[][] ZIDL_S(long j16);

    public native byte[] ZIDL_T(long j16);

    public native boolean ZIDL_U(long j16, long j17, String[] strArr);

    public native void ZIDL_V(long j16);

    public native void ZIDL_W(long j16, int i16);

    public native void ZIDL_esFfzitsC(Object obj, String str, String str2);
}
