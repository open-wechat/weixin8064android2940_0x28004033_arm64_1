package com.tencent.wechat.aff.affroam;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
class ZIDL_esFfF5WM5K {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202339a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202340b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f202341c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f202342d = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, int i16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_BX(Object obj, int i16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_CX(Object obj, int i16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_EI(long j16, float f16, byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202339a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_FI(long j16, int i16) {
        ConcurrentHashMap concurrentHashMap = this.f202340b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_GI(long j16, String str) {
        ConcurrentHashMap concurrentHashMap = this.f202341c;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_HI(long j16, boolean z16, boolean z17) {
        ConcurrentHashMap concurrentHashMap = this.f202342d;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public native void ZIDL_AV(long j16, Object obj, long j17, boolean z16);

    public native void ZIDL_BV(long j16, Object obj, long j17, String[] strArr);

    public native void ZIDL_CV(long j16, Object obj, long j17);

    public native byte[] ZIDL_D(long j16, long j17);

    public native void ZIDL_esFfF5WM5C(Object obj, String str, String str2);
}
