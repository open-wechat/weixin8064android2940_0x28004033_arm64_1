package com.tencent.mm.plugin.appbrand.jsruntime;

import java.util.Collections;

/* loaded from: classes.dex */
public enum t0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f79127d = null;

    t0() {
    }

    @Override // zq.q
    public Object get() {
        Object r0Var = this.f79127d;
        if (r0Var == null) {
            synchronized (this) {
                r0Var = this.f79127d;
                if (r0Var == null) {
                    r0Var = new r0();
                    this.f79127d = r0Var;
                }
            }
        }
        return (r0) r0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return s0.f79124a;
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
        return "provider ".concat(r0.class.getName());
    }
}
