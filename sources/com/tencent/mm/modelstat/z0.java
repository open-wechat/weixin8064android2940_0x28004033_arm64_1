package com.tencent.mm.modelstat;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum z0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f67481d = null;

    z0() {
    }

    @Override // zq.q
    public Object get() {
        Object w0Var = this.f67481d;
        if (w0Var == null) {
            synchronized (this) {
                w0Var = this.f67481d;
                if (w0Var == null) {
                    w0Var = new w0();
                    this.f67481d = w0Var;
                }
            }
        }
        return (w0) w0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return x0.f67470a;
            case "onProcess":
                return y0.f67473a;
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
        return "provider ".concat(w0.class.getName());
    }
}
