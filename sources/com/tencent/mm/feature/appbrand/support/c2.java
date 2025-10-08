package com.tencent.mm.feature.appbrand.support;

import java.util.Collections;

/* loaded from: classes.dex */
public enum c2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61956d = null;

    c2() {
    }

    @Override // zq.q
    public Object get() {
        Object b2Var = this.f61956d;
        if (b2Var == null) {
            synchronized (this) {
                b2Var = this.f61956d;
                if (b2Var == null) {
                    b2Var = new b2();
                    this.f61956d = b2Var;
                }
            }
        }
        return (b2) b2Var;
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
        return "provider ".concat(b2.class.getName());
    }
}
