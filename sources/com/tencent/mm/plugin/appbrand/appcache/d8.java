package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum d8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71112d = null;

    d8() {
    }

    @Override // zq.q
    public Object get() {
        Object b8Var = this.f71112d;
        if (b8Var == null) {
            synchronized (this) {
                b8Var = this.f71112d;
                if (b8Var == null) {
                    b8Var = new b8();
                    this.f71112d = b8Var;
                }
            }
        }
        return (b8) b8Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return c8.f71099a;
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
        return "provider ".concat(b8.class.getName());
    }
}
