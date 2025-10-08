package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes.dex */
public enum c5 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f139170d = null;

    c5() {
    }

    @Override // zq.q
    public Object get() {
        Object b5Var = this.f139170d;
        if (b5Var == null) {
            synchronized (this) {
                b5Var = this.f139170d;
                if (b5Var == null) {
                    b5Var = new b5();
                    this.f139170d = b5Var;
                }
            }
        }
        return (b5) b5Var;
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
        return "provider ".concat(b5.class.getName());
    }
}
