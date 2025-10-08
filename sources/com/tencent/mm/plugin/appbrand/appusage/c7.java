package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum c7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72000d = null;

    c7() {
    }

    @Override // zq.q
    public Object get() {
        Object a7Var = this.f72000d;
        if (a7Var == null) {
            synchronized (this) {
                a7Var = this.f72000d;
                if (a7Var == null) {
                    a7Var = new a7();
                    this.f72000d = a7Var;
                }
            }
        }
        return (a7) a7Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b7.f71988a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "UpdateWxaUsageListNotify");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a7.class.getName());
    }
}
