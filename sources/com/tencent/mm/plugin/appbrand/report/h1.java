package com.tencent.mm.plugin.appbrand.report;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum h1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f82783d = null;

    h1() {
    }

    @Override // zq.q
    public Object get() {
        Object g1Var = this.f82783d;
        if (g1Var == null) {
            synchronized (this) {
                g1Var = this.f82783d;
                if (g1Var == null) {
                    g1Var = new g1();
                    this.f82783d = g1Var;
                }
            }
        }
        return (g1) g1Var;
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
        return "provider ".concat(g1.class.getName());
    }
}
