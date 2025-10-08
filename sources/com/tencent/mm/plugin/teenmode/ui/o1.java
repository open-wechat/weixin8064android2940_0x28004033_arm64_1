package com.tencent.mm.plugin.teenmode.ui;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum o1 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f163185d = null;

    o1() {
    }

    @Override // zq.q
    public Object get() {
        Object m1Var = this.f163185d;
        if (m1Var == null) {
            synchronized (this) {
                m1Var = this.f163185d;
                if (m1Var == null) {
                    m1Var = new m1();
                    this.f163185d = m1Var;
                }
            }
        }
        return (m1) m1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n1.f163174a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 2);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m1.class.getName());
    }
}
