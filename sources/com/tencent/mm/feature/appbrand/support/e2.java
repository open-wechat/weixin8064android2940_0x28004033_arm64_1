package com.tencent.mm.feature.appbrand.support;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61964d = null;

    e2() {
    }

    @Override // zq.q
    public Object get() {
        Object d2Var = this.f61964d;
        if (d2Var == null) {
            synchronized (this) {
                d2Var = this.f61964d;
                if (d2Var == null) {
                    d2Var = new d2();
                    this.f61964d = d2Var;
                }
            }
        }
        return (d2) d2Var;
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
        return "provider ".concat(d2.class.getName());
    }
}
