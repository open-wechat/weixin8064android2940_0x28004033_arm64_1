package com.tencent.mm.plugin.messenger.foundation;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum c2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139859d = null;

    c2() {
    }

    @Override // zq.q
    public Object get() {
        Object pluginMessengerFoundation = this.f139859d;
        if (pluginMessengerFoundation == null) {
            synchronized (this) {
                pluginMessengerFoundation = this.f139859d;
                if (pluginMessengerFoundation == null) {
                    pluginMessengerFoundation = new PluginMessengerFoundation();
                    this.f139859d = pluginMessengerFoundation;
                }
            }
        }
        return (PluginMessengerFoundation) pluginMessengerFoundation;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return a2.f139848a;
            case "onProcess":
                return b2.f139853a;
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
        return "provider ".concat(PluginMessengerFoundation.class.getName());
    }
}
