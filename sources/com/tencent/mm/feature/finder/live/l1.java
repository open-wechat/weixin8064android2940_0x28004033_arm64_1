package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes.dex */
public enum l1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62951d = null;

    l1() {
    }

    @Override // zq.q
    public Object get() {
        Object k1Var = this.f62951d;
        if (k1Var == null) {
            synchronized (this) {
                k1Var = this.f62951d;
                if (k1Var == null) {
                    k1Var = new k1();
                    this.f62951d = k1Var;
                }
            }
        }
        return (k1) k1Var;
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
        return "provider ".concat(k1.class.getName());
    }
}
