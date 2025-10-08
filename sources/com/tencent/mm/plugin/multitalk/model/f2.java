package com.tencent.mm.plugin.multitalk.model;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f141153d = null;

    f2() {
    }

    @Override // zq.q
    public Object get() {
        Object d2Var = this.f141153d;
        if (d2Var == null) {
            synchronized (this) {
                d2Var = this.f141153d;
                if (d2Var == null) {
                    d2Var = new d2();
                    this.f141153d = d2Var;
                }
            }
        }
        return (d2) d2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e2.f141132a;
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
        return "provider ".concat(d2.class.getName());
    }
}
