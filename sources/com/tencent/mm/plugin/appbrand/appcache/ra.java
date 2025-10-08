package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum ra implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71544d = null;

    ra() {
    }

    @Override // zq.q
    public Object get() {
        Object paVar = this.f71544d;
        if (paVar == null) {
            synchronized (this) {
                paVar = this.f71544d;
                if (paVar == null) {
                    paVar = new pa();
                    this.f71544d = paVar;
                }
            }
        }
        return (pa) paVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return qa.f71526a;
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
        return "provider ".concat(pa.class.getName());
    }
}
