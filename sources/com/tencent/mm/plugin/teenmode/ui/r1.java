package com.tencent.mm.plugin.teenmode.ui;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum r1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f163220d = null;

    r1() {
    }

    @Override // zq.q
    public Object get() {
        Object p1Var = this.f163220d;
        if (p1Var == null) {
            synchronized (this) {
                p1Var = this.f163220d;
                if (p1Var == null) {
                    p1Var = new p1();
                    this.f163220d = p1Var;
                }
            }
        }
        return (p1) p1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return q1.f163204a;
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
        return Objects.equals(obj, 3);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p1.class.getName());
    }
}
