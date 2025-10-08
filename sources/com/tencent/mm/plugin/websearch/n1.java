package com.tencent.mm.plugin.websearch;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum n1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f171577d = null;

    n1() {
    }

    @Override // zq.q
    public Object get() {
        Object m1Var = this.f171577d;
        if (m1Var == null) {
            synchronized (this) {
                m1Var = this.f171577d;
                if (m1Var == null) {
                    m1Var = new m1();
                    this.f171577d = m1Var;
                }
            }
        }
        return (m1) m1Var;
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
        return "provider ".concat(m1.class.getName());
    }
}
