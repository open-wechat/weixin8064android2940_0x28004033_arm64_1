package com.tencent.mm.plugin.appbrand.app;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum b1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70688d = null;

    b1() {
    }

    @Override // zq.q
    public Object get() {
        Object y0Var = this.f70688d;
        if (y0Var == null) {
            synchronized (this) {
                y0Var = this.f70688d;
                if (y0Var == null) {
                    y0Var = new y0();
                    this.f70688d = y0Var;
                }
            }
        }
        return (y0) y0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return z0.f71001a;
            case "onProcess":
                return a1.f70659a;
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
        return "provider ".concat(y0.class.getName());
    }
}
