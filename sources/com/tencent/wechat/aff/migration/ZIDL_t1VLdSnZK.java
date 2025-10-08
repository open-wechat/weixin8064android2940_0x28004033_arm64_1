package com.tencent.wechat.aff.migration;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.s;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import sg1.q1;

/* loaded from: classes15.dex */
class ZIDL_t1VLdSnZK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202945a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202946b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f202947c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f202948d = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_GX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_IX(Object obj) {
        ((q1) ((e) obj)).getClass();
        m2.j("MM.Mig.RoamMigrationService", "Pause migration task complete", null);
    }

    private void ZIDL_JX(Object obj, boolean z16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_MX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_SX(Object obj, byte[][] bArr) {
        s.e.a(obj);
        ZidlUtil.mmpbListUnSerializeFromBasic(s.f244117g, bArr);
        throw null;
    }

    private void ZIDL_TX(Object obj, byte[][] bArr) {
        s.e.a(obj);
        ZidlUtil.mmpbListUnSerializeFromBasic(s.f244117g, bArr);
        throw null;
    }

    private void ZIDL_VI() {
        ConcurrentHashMap concurrentHashMap = this.f202945a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_WI(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202946b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_XI(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202947c;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_YI(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202948d;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public native void ZIDL_A(long j16, String str, String str2);

    public native void ZIDL_B(long j16);

    public native void ZIDL_C(long j16, String str, String str2);

    public native boolean ZIDL_D(long j16);

    public native byte[] ZIDL_E(long j16, String str, byte[] bArr);

    public native byte[] ZIDL_F(long j16);

    public native void ZIDL_GV(long j16, Object obj, byte[][] bArr);

    public native void ZIDL_H(long j16, boolean z16);

    public native void ZIDL_IV(long j16, Object obj);

    public native void ZIDL_JV(long j16, Object obj);

    public native void ZIDL_K(long j16);

    public native void ZIDL_L(long j16, byte[] bArr);

    public native void ZIDL_MV(long j16, Object obj);

    public native void ZIDL_N(long j16, byte[] bArr);

    public native void ZIDL_O(long j16, byte[] bArr);

    public native long ZIDL_P(long j16);

    public native void ZIDL_Q(long j16, byte[] bArr);

    public native byte[] ZIDL_R(long j16);

    public native void ZIDL_SV(long j16, Object obj);

    public native void ZIDL_TV(long j16, Object obj);

    public native boolean ZIDL_U(long j16);

    public native void ZIDL_t1VLdSnZC(Object obj, String str, String str2);
}
