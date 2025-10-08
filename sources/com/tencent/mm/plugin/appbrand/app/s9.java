package com.tencent.mm.plugin.appbrand.app;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum s9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70923d = null;

    s9() {
    }

    @Override // zq.q
    public Object get() {
        Object h9Var = this.f70923d;
        if (h9Var == null) {
            synchronized (this) {
                h9Var = this.f70923d;
                if (h9Var == null) {
                    h9Var = new h9();
                    this.f70923d = h9Var;
                }
            }
        }
        return (h9) h9Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return q9.f70902a;
            case "onProcess":
                return r9.f70908a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h9.class.getName());
    }
}
