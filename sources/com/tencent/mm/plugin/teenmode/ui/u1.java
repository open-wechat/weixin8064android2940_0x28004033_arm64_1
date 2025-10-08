package com.tencent.mm.plugin.teenmode.ui;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum u1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f163245d = null;

    u1() {
    }

    @Override // zq.q
    public Object get() {
        Object s1Var = this.f163245d;
        if (s1Var == null) {
            synchronized (this) {
                s1Var = this.f163245d;
                if (s1Var == null) {
                    s1Var = new s1();
                    this.f163245d = s1Var;
                }
            }
        }
        return (s1) s1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t1.f163235a;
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
        return Objects.equals(obj, Integer.MAX_VALUE);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s1.class.getName());
    }
}
