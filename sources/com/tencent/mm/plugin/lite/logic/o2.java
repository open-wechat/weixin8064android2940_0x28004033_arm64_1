package com.tencent.mm.plugin.lite.logic;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum o2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f135378d = null;

    o2() {
    }

    @Override // zq.q
    public Object get() {
        Object m2Var = this.f135378d;
        if (m2Var == null) {
            synchronized (this) {
                m2Var = this.f135378d;
                if (m2Var == null) {
                    m2Var = new m2();
                    this.f135378d = m2Var;
                }
            }
        }
        return (m2) m2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n2.f135372a;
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
        return Objects.equals(obj, "LiteAppDevPackage");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m2.class.getName());
    }
}
