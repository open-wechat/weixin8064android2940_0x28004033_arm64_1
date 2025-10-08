package com.tencent.wechat.aff.brand_service;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
class ZIDL_eRuvJ9_xhK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202658a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202659b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f202660c = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AI(String str) {
        ConcurrentHashMap concurrentHashMap = this.f202658a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_DI(String str) {
        ConcurrentHashMap concurrentHashMap = this.f202659b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_FI(int i16, long j16, String str, String str2) {
        ConcurrentHashMap concurrentHashMap = this.f202660c;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public native void ZIDL_B(long j16, int i16, String str, String str2);

    public native void ZIDL_C(long j16, String str);

    public native void ZIDL_E(long j16, String str);

    public native void ZIDL_G(long j16, int i16, long j17, String str, String str2);

    public native byte[] ZIDL_H(long j16, int i16);

    public native boolean ZIDL_I(long j16, String str, String str2);

    public native boolean ZIDL_J(long j16, String str, String str2);

    public native boolean ZIDL_K(long j16, long j17, String str);

    public native boolean ZIDL_L(long j16, long j17, int i16);

    public native void ZIDL_eRuvJ9_xhC(Object obj, String str, String str2);
}
