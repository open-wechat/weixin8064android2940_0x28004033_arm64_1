package com.tencent.mm.plugin.teenmode.ui;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum c3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f163053d = null;

    c3() {
    }

    @Override // zq.q
    public Object get() {
        Object a3Var = this.f163053d;
        if (a3Var == null) {
            synchronized (this) {
                a3Var = this.f163053d;
                if (a3Var == null) {
                    a3Var = new a3();
                    this.f163053d = a3Var;
                }
            }
        }
        return (a3) a3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b3.f163037a;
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
        return Objects.equals(obj, 7);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a3.class.getName());
    }
}
