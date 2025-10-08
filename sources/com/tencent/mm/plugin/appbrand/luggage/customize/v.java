package com.tencent.mm.plugin.appbrand.luggage.customize;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f80648d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f80648d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f80648d;
                if (tVar == null) {
                    tVar = new t();
                    this.f80648d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return u.f80645a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
