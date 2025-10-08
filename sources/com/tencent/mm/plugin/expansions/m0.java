package com.tencent.mm.plugin.expansions;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum m0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f94222d = null;

    m0() {
    }

    @Override // zq.q
    public Object get() {
        Object pluginExpansions = this.f94222d;
        if (pluginExpansions == null) {
            synchronized (this) {
                pluginExpansions = this.f94222d;
                if (pluginExpansions == null) {
                    pluginExpansions = new PluginExpansions();
                    this.f94222d = pluginExpansions;
                }
            }
        }
        return (PluginExpansions) pluginExpansions;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return l0.f94218a;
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
        return "provider ".concat(PluginExpansions.class.getName());
    }
}
