package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes.dex */
public enum l5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62958d = null;

    l5() {
    }

    @Override // zq.q
    public Object get() {
        Object k5Var = this.f62958d;
        if (k5Var == null) {
            synchronized (this) {
                k5Var = this.f62958d;
                if (k5Var == null) {
                    k5Var = new k5();
                    this.f62958d = k5Var;
                }
            }
        }
        return (k5) k5Var;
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
        return "provider ".concat(k5.class.getName());
    }
}
