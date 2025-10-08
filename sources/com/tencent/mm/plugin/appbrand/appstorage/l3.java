package com.tencent.mm.plugin.appbrand.appstorage;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71861d = null;

    l3() {
    }

    @Override // zq.q
    public Object get() {
        Object j3Var = this.f71861d;
        if (j3Var == null) {
            synchronized (this) {
                j3Var = this.f71861d;
                if (j3Var == null) {
                    j3Var = new j3();
                    this.f71861d = j3Var;
                }
            }
        }
        return (j3) j3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k3.f71852a;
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
        return "provider ".concat(j3.class.getName());
    }
}
