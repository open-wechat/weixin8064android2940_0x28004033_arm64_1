package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71143d = null;

    f5() {
    }

    @Override // zq.q
    public Object get() {
        Object objDa = this.f71143d;
        if (objDa == null) {
            synchronized (this) {
                objDa = this.f71143d;
                if (objDa == null) {
                    objDa = b5.da();
                    this.f71143d = objDa;
                }
            }
        }
        return (b5) objDa;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e5.f71129a;
            case "creator":
                return b5.class;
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
        return "provider ".concat(b5.class.getName());
    }
}
