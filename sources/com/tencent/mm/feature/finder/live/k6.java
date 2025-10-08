package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes.dex */
public enum k6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62945d = null;

    k6() {
    }

    @Override // zq.q
    public Object get() {
        Object j6Var = this.f62945d;
        if (j6Var == null) {
            synchronized (this) {
                j6Var = this.f62945d;
                if (j6Var == null) {
                    j6Var = new j6();
                    this.f62945d = j6Var;
                }
            }
        }
        return (j6) j6Var;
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
        return "provider ".concat(j6.class.getName());
    }
}
