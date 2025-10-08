package com.tencent.mm.legacy.app;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f64533d = null;

    z0() {
    }

    @Override // zq.q
    public Object get() {
        Object y0Var = this.f64533d;
        if (y0Var == null) {
            synchronized (this) {
                y0Var = this.f64533d;
                if (y0Var == null) {
                    y0Var = new y0();
                    this.f64533d = y0Var;
                }
            }
        }
        return (y0) y0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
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
