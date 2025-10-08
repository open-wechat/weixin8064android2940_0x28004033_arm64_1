package com.tencent.mm.feature.performance;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63802d = null;

    v1() {
    }

    @Override // zq.q
    public Object get() {
        Object t1Var = this.f63802d;
        if (t1Var == null) {
            synchronized (this) {
                t1Var = this.f63802d;
                if (t1Var == null) {
                    t1Var = new t1();
                    this.f63802d = t1Var;
                }
            }
        }
        return (t1) t1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return u1.f63794a;
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return "provider ".concat(t1.class.getName());
    }
}
