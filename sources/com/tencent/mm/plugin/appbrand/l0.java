package com.tencent.mm.plugin.appbrand;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f79344d = null;

    l0() {
    }

    @Override // zq.q
    public Object get() {
        Object j0Var = this.f79344d;
        if (j0Var == null) {
            synchronized (this) {
                j0Var = this.f79344d;
                if (j0Var == null) {
                    j0Var = new j0();
                    this.f79344d = j0Var;
                }
            }
        }
        return (j0) j0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k0.f79138a;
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
        return "provider ".concat(j0.class.getName());
    }
}
