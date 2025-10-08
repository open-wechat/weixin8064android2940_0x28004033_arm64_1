package com.tencent.mm.plugin.zero;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum r0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178464d = null;

    r0() {
    }

    @Override // zq.q
    public Object get() {
        Object o0Var = this.f178464d;
        if (o0Var == null) {
            synchronized (this) {
                o0Var = this.f178464d;
                if (o0Var == null) {
                    o0Var = new o0();
                    this.f178464d = o0Var;
                }
            }
        }
        return (o0) o0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return p0.f178458a;
            case "onProcess":
                return q0.f178461a;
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
        return "provider ".concat(o0.class.getName());
    }
}
