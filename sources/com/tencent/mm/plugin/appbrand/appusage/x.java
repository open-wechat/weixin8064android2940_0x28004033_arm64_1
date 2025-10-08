package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72219d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f72219d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f72219d;
                if (vVar == null) {
                    vVar = new v();
                    this.f72219d = vVar;
                }
            }
        }
        return (v) vVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return w.f72198a;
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
        return "provider ".concat(v.class.getName());
    }
}
