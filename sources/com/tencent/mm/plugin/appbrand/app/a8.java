package com.tencent.mm.plugin.appbrand.app;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum a8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70682d = null;

    a8() {
    }

    @Override // zq.q
    public Object get() {
        Object pluginAppBrand = this.f70682d;
        if (pluginAppBrand == null) {
            synchronized (this) {
                pluginAppBrand = this.f70682d;
                if (pluginAppBrand == null) {
                    pluginAppBrand = new PluginAppBrand();
                    this.f70682d = pluginAppBrand;
                }
            }
        }
        return (PluginAppBrand) pluginAppBrand;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return y7.f70995a;
            case "onProcess":
                return z7.f71003a;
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
        return "provider ".concat(PluginAppBrand.class.getName());
    }
}
