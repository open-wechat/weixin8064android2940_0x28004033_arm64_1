package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import rg0.j1;

/* loaded from: classes6.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71430d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f71430d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f71430d;
                if (obj == null) {
                    obj = (m0) m0.f71422d.b();
                    if (obj == null) {
                        if (j1.b().f345558p) {
                            throw null;
                        }
                        throw new nt0.c();
                    }
                    this.f71430d = obj;
                }
            }
        }
        return (m0) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return n0.f71424a;
            case "onProcess":
                return o0.f71425a;
            case "creator":
                return m0.class;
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
        return "provider ".concat(m0.class.getName());
    }
}
