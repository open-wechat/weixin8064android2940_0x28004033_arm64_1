package com.tencent.mm.plugin.zero;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178418d = null;

    d1() {
    }

    @Override // zq.q
    public Object get() {
        Object c1Var = this.f178418d;
        if (c1Var == null) {
            synchronized (this) {
                c1Var = this.f178418d;
                if (c1Var == null) {
                    c1Var = new c1();
                    this.f178418d = c1Var;
                }
            }
        }
        return (c1) c1Var;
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
        return "provider ".concat(c1.class.getName());
    }
}
