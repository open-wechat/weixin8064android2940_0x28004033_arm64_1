package com.tencent.mm.feature.app.extension;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum m0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61906d = null;

    m0() {
    }

    @Override // zq.q
    public Object get() {
        Object k0Var = this.f61906d;
        if (k0Var == null) {
            synchronized (this) {
                k0Var = this.f61906d;
                if (k0Var == null) {
                    k0Var = new k0();
                    this.f61906d = k0Var;
                }
            }
        }
        return (k0) k0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l0.f61902a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "getkvidkeystg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k0.class.getName());
    }
}
