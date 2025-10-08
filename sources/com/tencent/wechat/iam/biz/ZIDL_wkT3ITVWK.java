package com.tencent.wechat.iam.biz;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
class ZIDL_wkT3ITVWK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202993a = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, byte[] bArr) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_CI(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202993a;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public native void ZIDL_AV(long j16, Object obj, byte[] bArr);

    public native byte[] ZIDL_B(long j16, byte[] bArr);

    public native void ZIDL_wkT3ITVWC(Object obj, String str, String str2);
}
