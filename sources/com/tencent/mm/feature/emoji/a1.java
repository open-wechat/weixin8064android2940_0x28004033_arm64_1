package com.tencent.mm.feature.emoji;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62219d = null;

    a1() {
    }

    @Override // zq.q
    public Object get() {
        Object y0Var = this.f62219d;
        if (y0Var == null) {
            synchronized (this) {
                y0Var = this.f62219d;
                if (y0Var == null) {
                    y0Var = new y0();
                    this.f62219d = y0Var;
                }
            }
        }
        return (y0) y0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return z0.f62739a;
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
        return "provider ".concat(y0.class.getName());
    }
}
