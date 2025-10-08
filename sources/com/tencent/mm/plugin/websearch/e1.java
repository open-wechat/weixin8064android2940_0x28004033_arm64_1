package com.tencent.mm.plugin.websearch;

import java.util.Collections;

/* loaded from: classes.dex */
public enum e1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f171517d = null;

    e1() {
    }

    @Override // zq.q
    public Object get() {
        Object d1Var = this.f171517d;
        if (d1Var == null) {
            synchronized (this) {
                d1Var = this.f171517d;
                if (d1Var == null) {
                    d1Var = new d1();
                    this.f171517d = d1Var;
                }
            }
        }
        return (d1) d1Var;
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
        return "provider ".concat(d1.class.getName());
    }
}
