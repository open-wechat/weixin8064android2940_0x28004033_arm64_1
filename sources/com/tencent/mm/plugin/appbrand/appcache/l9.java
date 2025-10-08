package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum l9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71258d = null;

    l9() {
    }

    @Override // zq.q
    public Object get() {
        Object j9Var = this.f71258d;
        if (j9Var == null) {
            synchronized (this) {
                j9Var = this.f71258d;
                if (j9Var == null) {
                    j9Var = new j9();
                    this.f71258d = j9Var;
                }
            }
        }
        return (j9) j9Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k9.f71245a;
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
        return Objects.equals(obj, "AppBrandNotify") || Objects.equals(obj, "AppPublicLibraryNotify") || Objects.equals(obj, "mmbizwxaconfig") || Objects.equals(obj, "ForceOpenAppNotify") || Objects.equals(obj, "AppBrandForceKill") || Objects.equals(obj, "AppBrandTestUpdateWxaUsageListNotify");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j9.class.getName());
    }
}
