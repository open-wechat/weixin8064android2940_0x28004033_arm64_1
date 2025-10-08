package com.tencent.wechat.aff.data_report;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import s.e;

/* loaded from: classes7.dex */
class ZIDL_MK0DaVBcK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202673a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202674b = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, byte[] bArr) {
        e.a(obj);
        throw null;
    }

    private void ZIDL_BX(Object obj) {
        e.a(obj);
        throw null;
    }

    private void ZIDL_FI(int i16, int i17, int i18) {
        ConcurrentHashMap concurrentHashMap = this.f202673a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_HI(int i16, String str) {
        ConcurrentHashMap concurrentHashMap = this.f202674b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            e.a(entry.getValue());
            throw null;
        }
    }

    public native void ZIDL_AV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_BV(long j16, Object obj, boolean z16);

    public native boolean ZIDL_C(long j16, String str);

    public native byte[] ZIDL_D(long j16, int i16, String str, String str2);

    public native byte[] ZIDL_E(long j16, int i16);

    public native void ZIDL_G(long j16, int i16, int i17, int i18);

    public native void ZIDL_I(long j16, int i16, String str);

    public native void ZIDL_MK0DaVBcC(Object obj, String str, String str2);
}
