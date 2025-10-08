package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum p7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70882d = null;

    p7() {
    }

    @Override // zq.q
    public Object get() {
        Object n7Var = this.f70882d;
        if (n7Var == null) {
            synchronized (this) {
                n7Var = this.f70882d;
                if (n7Var == null) {
                    n7Var = new n7();
                    this.f70882d = n7Var;
                }
            }
        }
        return (n7) n7Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return o7.f70866a;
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
        return "provider ".concat(n7.class.getName());
    }
}
