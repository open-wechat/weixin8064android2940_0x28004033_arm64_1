package com.tencent.mm.plugin.appbrand.jsruntime;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f79135d = null;

    y1() {
    }

    @Override // zq.q
    public Object get() {
        Object w1Var = this.f79135d;
        if (w1Var == null) {
            synchronized (this) {
                w1Var = this.f79135d;
                if (w1Var == null) {
                    w1Var = new w1();
                    this.f79135d = w1Var;
                }
            }
        }
        return (w1) w1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return x1.f79132a;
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
        return "provider ".concat(w1.class.getName());
    }
}
