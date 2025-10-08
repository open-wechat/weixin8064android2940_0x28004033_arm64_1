package com.tencent.mm.feature.performance;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63585d = null;

    b2() {
    }

    @Override // zq.q
    public Object get() {
        Object w1Var = this.f63585d;
        if (w1Var == null) {
            synchronized (this) {
                w1Var = this.f63585d;
                if (w1Var == null) {
                    w1Var = new w1();
                    this.f63585d = w1Var;
                }
            }
        }
        return (w1) w1Var;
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
        return "provider ".concat(w1.class.getName());
    }
}
