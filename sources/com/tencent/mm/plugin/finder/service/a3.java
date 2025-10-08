package com.tencent.mm.plugin.finder.service;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum a3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118558d = null;

    a3() {
    }

    @Override // zq.q
    public Object get() {
        Object z2Var = this.f118558d;
        if (z2Var == null) {
            synchronized (this) {
                z2Var = this.f118558d;
                if (z2Var == null) {
                    z2Var = new z2();
                    this.f118558d = z2Var;
                }
            }
        }
        return (z2) z2Var;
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
        return "provider ".concat(z2.class.getName());
    }
}
