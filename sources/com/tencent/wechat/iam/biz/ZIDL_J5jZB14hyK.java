package com.tencent.wechat.iam.biz;

import com.tencent.wechat.zidl2.ZidlObjHolder2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
class ZIDL_J5jZB14hyK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202975a = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, ZidlObjHolder2 zidlObjHolder2) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_BI(int i16, ZidlObjHolder2 zidlObjHolder2) {
        ConcurrentHashMap concurrentHashMap = this.f202975a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            if (i16 == 0 || i16 == 1 || i16 != 2) {
            }
            throw null;
        }
    }

    private void ZIDL_CX(Object obj, ZidlObjHolder2 zidlObjHolder2) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_DX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_EX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_HX(Object obj, boolean z16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_IX(Object obj, boolean z16) {
        s.e.a(obj);
        throw null;
    }

    public native void ZIDL_AV(long j16, Object obj, int i16);

    public native void ZIDL_CV(long j16, Object obj);

    public native void ZIDL_DV(long j16, Object obj, ZidlObjHolder2 zidlObjHolder2, int i16);

    public native void ZIDL_EV(long j16, Object obj, String str);

    public native void ZIDL_F(long j16, boolean z16);

    public native void ZIDL_G(long j16);

    public native void ZIDL_HV(long j16, Object obj);

    public native void ZIDL_IV(long j16, Object obj, boolean z16);

    public native void ZIDL_J5jZB14hyC(Object obj, String str, String str2);
}
