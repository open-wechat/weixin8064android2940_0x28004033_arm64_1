package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum n0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62538d = null;

    n0() {
    }

    @Override // zq.q
    public Object get() {
        Object m0Var = this.f62538d;
        if (m0Var == null) {
            synchronized (this) {
                m0Var = this.f62538d;
                if (m0Var == null) {
                    m0Var = new m0();
                    this.f62538d = m0Var;
                }
            }
        }
        return (m0) m0Var;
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
        return "provider ".concat(m0.class.getName());
    }
}
