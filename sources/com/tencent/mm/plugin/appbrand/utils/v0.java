package com.tencent.mm.plugin.appbrand.utils;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum v0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85335d = null;

    v0() {
    }

    @Override // zq.q
    public Object get() {
        Object t0Var = this.f85335d;
        if (t0Var == null) {
            synchronized (this) {
                t0Var = this.f85335d;
                if (t0Var == null) {
                    t0Var = new t0();
                    this.f85335d = t0Var;
                }
            }
        }
        return (t0) t0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return u0.f85326a;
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
        return "provider ".concat(t0.class.getName());
    }
}
