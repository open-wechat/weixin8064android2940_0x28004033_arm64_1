package com.tencent.mm.feature.performance;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum x2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63828d = null;

    x2() {
    }

    @Override // zq.q
    public Object get() {
        Object c2Var = this.f63828d;
        if (c2Var == null) {
            synchronized (this) {
                c2Var = this.f63828d;
                if (c2Var == null) {
                    c2Var = new c2();
                    this.f63828d = c2Var;
                }
            }
        }
        return (c2) c2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return v2.f63803a;
            case "onProcess":
                return w2.f63820a;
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
        return "provider ".concat(c2.class.getName());
    }
}
