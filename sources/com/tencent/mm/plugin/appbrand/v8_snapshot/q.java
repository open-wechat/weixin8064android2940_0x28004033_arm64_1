package com.tencent.mm.plugin.appbrand.v8_snapshot;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85557d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f85557d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f85557d;
                if (oVar == null) {
                    oVar = new o();
                    this.f85557d = oVar;
                }
            }
        }
        return (o) oVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return p.f85549a;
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
        return "provider ".concat(o.class.getName());
    }
}
