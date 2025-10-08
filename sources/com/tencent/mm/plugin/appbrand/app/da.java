package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum da implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70720d = null;

    da() {
    }

    @Override // zq.q
    public Object get() {
        Object z9Var = this.f70720d;
        if (z9Var == null) {
            synchronized (this) {
                z9Var = this.f70720d;
                if (z9Var == null) {
                    z9Var = new z9();
                    this.f70720d = z9Var;
                }
            }
        }
        return (z9) z9Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return ca.f70707a;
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
        return "provider ".concat(z9.class.getName());
    }
}
