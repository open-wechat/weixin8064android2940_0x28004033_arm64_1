package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes.dex */
public enum n5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62986d = null;

    n5() {
    }

    @Override // zq.q
    public Object get() {
        Object m5Var = this.f62986d;
        if (m5Var == null) {
            synchronized (this) {
                m5Var = this.f62986d;
                if (m5Var == null) {
                    m5Var = new m5();
                    this.f62986d = m5Var;
                }
            }
        }
        return (m5) m5Var;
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
        return "provider ".concat(m5.class.getName());
    }
}
