package com.tencent.mm.feature.performance;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum h3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63640d = null;

    h3() {
    }

    @Override // zq.q
    public Object get() {
        Object g3Var = this.f63640d;
        if (g3Var == null) {
            synchronized (this) {
                g3Var = this.f63640d;
                if (g3Var == null) {
                    g3Var = new g3();
                    this.f63640d = g3Var;
                }
            }
        }
        return (g3) g3Var;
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
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g3.class.getName());
    }
}
