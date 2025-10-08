package com.tencent.mm.pluginsdk.model;

import java.util.Collections;

/* loaded from: classes.dex */
public enum k0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f179061d = null;

    k0() {
    }

    @Override // zq.q
    public Object get() {
        Object j0Var = this.f179061d;
        if (j0Var == null) {
            synchronized (this) {
                j0Var = this.f179061d;
                if (j0Var == null) {
                    j0Var = new j0();
                    this.f179061d = j0Var;
                }
            }
        }
        return (j0) j0Var;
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
        return "provider ".concat(j0.class.getName());
    }
}
