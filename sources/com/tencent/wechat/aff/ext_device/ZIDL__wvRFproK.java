package com.tencent.wechat.aff.ext_device;

import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
class ZIDL__wvRFproK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202750a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202751b = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_CI(boolean z16, byte[][] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202750a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            ZidlUtil.mmpbListUnSerializeFromBasic(d.f202755s, bArr);
            throw null;
        }
    }

    private void ZIDL_EI() {
        ConcurrentHashMap concurrentHashMap = this.f202751b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public native void ZIDL_A(long j16, int i16, int i17, String str);

    public native byte[][] ZIDL_B(long j16);

    public native void ZIDL_D(long j16);

    public native String ZIDL_F(long j16);

    public native String ZIDL_G(long j16);

    public native void ZIDL_H(long j16, String str, String str2);

    public native void ZIDL__wvRFproC(Object obj, String str, String str2);
}
