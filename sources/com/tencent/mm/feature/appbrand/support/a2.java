package com.tencent.mm.feature.appbrand.support;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum a2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61948d = null;

    a2() {
    }

    @Override // zq.q
    public Object get() {
        Object x1Var = this.f61948d;
        if (x1Var == null) {
            synchronized (this) {
                x1Var = this.f61948d;
                if (x1Var == null) {
                    x1Var = new x1();
                    this.f61948d = x1Var;
                }
            }
        }
        return (x1) x1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return y1.f62028a;
            case "onProcess":
                return z1.f62031a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x1.class.getName());
    }
}
