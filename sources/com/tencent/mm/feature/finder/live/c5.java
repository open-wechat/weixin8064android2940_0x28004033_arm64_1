package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes.dex */
public enum c5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62787d = null;

    c5() {
    }

    @Override // zq.q
    public Object get() {
        Object b5Var = this.f62787d;
        if (b5Var == null) {
            synchronized (this) {
                b5Var = this.f62787d;
                if (b5Var == null) {
                    b5Var = new b5();
                    this.f62787d = b5Var;
                }
            }
        }
        return (b5) b5Var;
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
        return "provider ".concat(b5.class.getName());
    }
}
