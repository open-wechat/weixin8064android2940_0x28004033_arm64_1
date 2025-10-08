package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum o1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62546d = null;

    o1() {
    }

    @Override // zq.q
    public Object get() {
        Object n1Var = this.f62546d;
        if (n1Var == null) {
            synchronized (this) {
                n1Var = this.f62546d;
                if (n1Var == null) {
                    n1Var = new n1();
                    this.f62546d = n1Var;
                }
            }
        }
        return (n1) n1Var;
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
        return "provider ".concat(n1.class.getName());
    }
}
