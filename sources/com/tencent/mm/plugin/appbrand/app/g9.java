package com.tencent.mm.plugin.appbrand.app;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum g9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70764d = null;

    g9() {
    }

    @Override // zq.q
    public Object get() {
        Object e9Var = this.f70764d;
        if (e9Var == null) {
            synchronized (this) {
                e9Var = this.f70764d;
                if (e9Var == null) {
                    e9Var = new e9();
                    this.f70764d = e9Var;
                }
            }
        }
        return (e9) e9Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f9.f70748a;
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
        return Objects.equals(obj, CollectRuntimeInfoEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e9.class.getName());
    }
}
