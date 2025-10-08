package com.tencent.mm.feature.appbrand.support;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum d0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61959d = null;

    d0() {
    }

    @Override // zq.q
    public Object get() {
        Object c0Var = this.f61959d;
        if (c0Var == null) {
            synchronized (this) {
                c0Var = this.f61959d;
                if (c0Var == null) {
                    c0Var = new c0();
                    this.f61959d = c0Var;
                }
            }
        }
        return (c0) c0Var;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c0.class.getName());
    }
}
