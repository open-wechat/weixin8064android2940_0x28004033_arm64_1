package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139413d = null;

    u6() {
    }

    @Override // zq.q
    public Object get() {
        Object t6Var = this.f139413d;
        if (t6Var == null) {
            synchronized (this) {
                t6Var = this.f139413d;
                if (t6Var == null) {
                    t6Var = new t6();
                    this.f139413d = t6Var;
                }
            }
        }
        return (t6) t6Var;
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
        return "provider ".concat(t6.class.getName());
    }
}
