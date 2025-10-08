package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum ic implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f79809d = null;

    ic() {
    }

    @Override // zq.q
    public Object get() {
        Object gcVar = this.f79809d;
        if (gcVar == null) {
            synchronized (this) {
                gcVar = this.f79809d;
                if (gcVar == null) {
                    gcVar = new gc();
                    this.f79809d = gcVar;
                }
            }
        }
        return (gc) gcVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return hc.f79790a;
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
        return Objects.equals(obj, StartAppBrandUIFromOuterEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(gc.class.getName());
    }
}
