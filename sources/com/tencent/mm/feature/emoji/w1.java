package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum w1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62688d = null;

    w1() {
    }

    @Override // zq.q
    public Object get() {
        Object v1Var = this.f62688d;
        if (v1Var == null) {
            synchronized (this) {
                v1Var = this.f62688d;
                if (v1Var == null) {
                    v1Var = new v1();
                    this.f62688d = v1Var;
                }
            }
        }
        return (v1) v1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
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
        return "provider ".concat(v1.class.getName());
    }
}
