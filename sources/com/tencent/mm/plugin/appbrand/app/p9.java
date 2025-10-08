package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum p9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70885d = null;

    p9() {
    }

    @Override // zq.q
    public Object get() {
        Object n9Var = this.f70885d;
        if (n9Var == null) {
            synchronized (this) {
                n9Var = this.f70885d;
                if (n9Var == null) {
                    n9Var = new n9();
                    this.f70885d = n9Var;
                }
            }
        }
        return (n9) n9Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return o9.f70867a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n9.class.getName());
    }
}
