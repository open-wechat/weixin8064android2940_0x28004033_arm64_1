package com.tencent.mm.plugin.finder.service;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum n2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118714d = null;

    n2() {
    }

    @Override // zq.q
    public Object get() {
        Object m2Var = this.f118714d;
        if (m2Var == null) {
            synchronized (this) {
                m2Var = this.f118714d;
                if (m2Var == null) {
                    m2Var = new m2();
                    this.f118714d = m2Var;
                }
            }
        }
        return (m2) m2Var;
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
        return "provider ".concat(m2.class.getName());
    }
}
