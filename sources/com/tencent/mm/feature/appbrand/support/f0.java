package com.tencent.mm.feature.appbrand.support;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61967d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f61967d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f61967d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f61967d = e0Var;
                }
            }
        }
        return (e0) e0Var;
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
        return "provider ".concat(e0.class.getName());
    }
}
