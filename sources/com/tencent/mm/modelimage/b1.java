package com.tencent.mm.modelimage;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum b1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f66821d = null;

    b1() {
    }

    @Override // zq.q
    public Object get() {
        Object z0Var = this.f66821d;
        if (z0Var == null) {
            synchronized (this) {
                z0Var = this.f66821d;
                if (z0Var == null) {
                    z0Var = new z0();
                    this.f66821d = z0Var;
                }
            }
        }
        return (z0) z0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a1.f66817a;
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
        return Objects.equals(obj, "local_cdn_img_cache");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z0.class.getName());
    }
}
