package com.tencent.wechat.iam.biz;

import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.kb0;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes9.dex */
class ZIDL_MvRZB14SLK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202979a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202980b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f202981c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f202982d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f202983e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f202984f = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_ABI(int i16, boolean z16) {
        ConcurrentHashMap concurrentHashMap = this.f202982d;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_BBI(int i16, byte[][] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202983e;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            ZidlUtil.mmpbListUnSerializeFromBasic(kb0.f241598q, bArr);
            throw null;
        }
    }

    private void ZIDL_CBI(int i16, boolean z16, int i17, String str) {
        ConcurrentHashMap concurrentHashMap = this.f202984f;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public static native void ZIDL_MvRZB14SLD(long j16, String str, String str2);

    private void ZIDL_XI(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202979a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_YI(byte[] bArr, byte[] bArr2) {
        ConcurrentHashMap concurrentHashMap = this.f202980b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            kb0 kb0Var = kb0.f241598q;
            throw null;
        }
    }

    private void ZIDL_ZI(byte[][] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202981c;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            ZidlUtil.mmpbListUnSerializeFromBasic(kb0.f241598q, bArr);
            throw null;
        }
    }

    public native void ZIDL_B(long j16, int i16, byte[] bArr);

    public native void ZIDL_C(long j16, int i16, byte[][] bArr);

    public native void ZIDL_D(long j16, int i16);

    public native int ZIDL_E(long j16);

    public native String ZIDL_F(long j16);

    public native boolean ZIDL_G(long j16);

    public native byte[] ZIDL_H(long j16);

    public native boolean ZIDL_I(long j16);

    public native boolean ZIDL_J(long j16);

    public native boolean ZIDL_K(long j16);

    public native boolean ZIDL_L(long j16);

    public native int ZIDL_M(long j16);

    public native void ZIDL_MvRZB14SLC(Object obj, String str, String str2, Object obj2);

    public native byte[] ZIDL_N(long j16, int i16);

    public native byte[][] ZIDL_O(long j16);

    public native byte[] ZIDL_P(long j16);

    public native void ZIDL_Q(long j16);

    public native void ZIDL_R(long j16, int i16);

    public native void ZIDL_S(long j16, int i16);

    public native void ZIDL_T(long j16, String[] strArr, boolean z16);

    public native void ZIDL_U(long j16, int i16, int i17);

    public native void ZIDL_V(long j16);

    public native void ZIDL_W(long j16);
}
