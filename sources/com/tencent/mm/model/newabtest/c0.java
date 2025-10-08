package com.tencent.mm.model.newabtest;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f66292d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f66292d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f66292d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f66292d = a0Var;
                }
            }
        }
        return (a0) a0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return b0.f66289a;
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
        return "provider ".concat(a0.class.getName());
    }
}
