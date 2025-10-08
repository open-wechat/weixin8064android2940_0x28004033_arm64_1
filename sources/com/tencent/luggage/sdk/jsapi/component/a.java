package com.tencent.luggage.sdk.jsapi.component;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: d */
    public com.tencent.mm.plugin.appbrand.jsapi.l f28860d;

    /* renamed from: e */
    public final Map f28861e = new HashMap(16);

    public a(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f28860d = lVar;
    }

    public final Collection E() {
        LinkedList linkedList;
        synchronized (this.f28861e) {
            linkedList = new LinkedList(((HashMap) this.f28861e).values());
        }
        return linkedList;
    }

    public final synchronized com.tencent.mm.plugin.appbrand.jsapi.l F() {
        return this.f28860d;
    }

    public final void G(Class cls, Object obj) {
        synchronized (this.f28861e) {
            ((HashMap) this.f28861e).put(cls, obj);
        }
    }

    public Object s(Class cls) {
        synchronized (this.f28861e) {
            Object objCast = cls.cast(((HashMap) this.f28861e).get(cls));
            if (objCast != null) {
                return objCast;
            }
            for (Object obj : ((HashMap) this.f28861e).values()) {
                if (cls.isInstance(obj)) {
                    return cls.cast(obj);
                }
            }
            return null;
        }
    }
}
