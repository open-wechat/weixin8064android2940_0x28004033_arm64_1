package com.tencent.mm.plugin.appbrand.v8_snapshot;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85531d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f85531d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f85531d;
                if (kVar == null) {
                    kVar = new k();
                    this.f85531d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return l.f85519a;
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
        return "provider ".concat(k.class.getName());
    }
}
