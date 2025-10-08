package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes.dex */
public enum a6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62759d = null;

    a6() {
    }

    @Override // zq.q
    public Object get() {
        Object z5Var = this.f62759d;
        if (z5Var == null) {
            synchronized (this) {
                z5Var = this.f62759d;
                if (z5Var == null) {
                    z5Var = new z5();
                    this.f62759d = z5Var;
                }
            }
        }
        return (z5) z5Var;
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
        return "provider ".concat(z5.class.getName());
    }
}
