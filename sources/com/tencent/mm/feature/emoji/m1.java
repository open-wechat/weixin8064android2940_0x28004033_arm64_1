package com.tencent.mm.feature.emoji;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum m1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62515d = null;

    m1() {
    }

    @Override // zq.q
    public Object get() {
        Object j1Var = this.f62515d;
        if (j1Var == null) {
            synchronized (this) {
                j1Var = this.f62515d;
                if (j1Var == null) {
                    j1Var = new j1();
                    this.f62515d = j1Var;
                }
            }
        }
        return (j1) j1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return k1.f62492a;
            case "onProcess":
                return l1.f62510a;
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
        return "provider ".concat(j1.class.getName());
    }
}
