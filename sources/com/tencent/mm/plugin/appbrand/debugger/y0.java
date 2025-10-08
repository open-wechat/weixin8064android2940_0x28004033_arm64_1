package com.tencent.mm.plugin.appbrand.debugger;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f73421d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object w0Var = this.f73421d;
        if (w0Var == null) {
            synchronized (this) {
                w0Var = this.f73421d;
                if (w0Var == null) {
                    w0Var = new w0();
                    this.f73421d = w0Var;
                }
            }
        }
        return (w0) w0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x0.f73415a;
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
        return Objects.equals(obj, "DebugAppCodeUpdated");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w0.class.getName());
    }
}
