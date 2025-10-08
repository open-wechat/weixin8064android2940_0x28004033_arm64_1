package com.tencent.mm.ipcinvoker.extension;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.r;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public abstract class l {

    /* renamed from: a */
    public static final Map f64354a = new WeakHashMap();

    public static void a(String str, Object obj, Class cls, r rVar) {
        boolean zA;
        try {
            zA = af0.a.a(cls, ve0.a.class);
        } catch (Exception unused) {
            zA = false;
        }
        boolean z16 = zA || rVar == null;
        d0.d(str, new XIPCInvoker$WrapperParcelable(cls.getName(), obj), z16 ? h.class : g.class, rVar == null ? null : new f(z16, rVar));
    }

    public static Object b(String str, Object obj, Class cls) {
        XIPCInvoker$WrapperParcelable xIPCInvoker$WrapperParcelable = (XIPCInvoker$WrapperParcelable) d0.f(str, new XIPCInvoker$WrapperParcelable(cls.getName(), obj), j.class);
        if (xIPCInvoker$WrapperParcelable != null) {
            return xIPCInvoker$WrapperParcelable.f64344e;
        }
        af0.c.c("IPC.XIPCInvoker", "sync invoke error, wrapper parcelable data is null!", new Object[0]);
        return null;
    }

    public static void c(r rVar) {
        r rVar2;
        if (rVar == null) {
            return;
        }
        Map map = f64354a;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) ((WeakHashMap) map).remove(rVar);
            rVar2 = weakReference == null ? null : (r) weakReference.get();
        }
        if (rVar2 != null) {
            d0.h(rVar2);
        }
        d0.h(rVar);
    }
}
