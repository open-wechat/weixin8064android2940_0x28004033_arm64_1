package com.tencent.mm.plugin.appbrand.v8_snapshot;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum e2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85454d = null;

    e2() {
    }

    @Override // zq.q
    public Object get() {
        Object b2Var = this.f85454d;
        if (b2Var == null) {
            synchronized (this) {
                b2Var = this.f85454d;
                if (b2Var == null) {
                    b2Var = new b2();
                    this.f85454d = b2Var;
                }
            }
        }
        return (b2) b2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return c2.f85441a;
            case "onProcess":
                return d2.f85445a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b2.class.getName());
    }
}
