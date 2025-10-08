package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70826d = null;

    l1() {
    }

    @Override // zq.q
    public Object get() {
        Object j1Var = this.f70826d;
        if (j1Var == null) {
            synchronized (this) {
                j1Var = this.f70826d;
                if (j1Var == null) {
                    j1Var = new j1();
                    this.f70826d = j1Var;
                }
            }
        }
        return (j1) j1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k1.f70807a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(j1.class.getName());
    }
}
