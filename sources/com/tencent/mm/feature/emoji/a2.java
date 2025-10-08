package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum a2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62222d = null;

    a2() {
    }

    @Override // zq.q
    public Object get() {
        Object z1Var = this.f62222d;
        if (z1Var == null) {
            synchronized (this) {
                z1Var = this.f62222d;
                if (z1Var == null) {
                    z1Var = new z1();
                    this.f62222d = z1Var;
                }
            }
        }
        return (z1) z1Var;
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
        return "provider ".concat(z1.class.getName());
    }
}
