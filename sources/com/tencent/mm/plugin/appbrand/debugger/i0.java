package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.autogen.events.ExptChangeEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f73343d = null;

    i0() {
    }

    @Override // zq.q
    public Object get() {
        Object g0Var = this.f73343d;
        if (g0Var == null) {
            synchronized (this) {
                g0Var = this.f73343d;
                if (g0Var == null) {
                    g0Var = new g0();
                    this.f73343d = g0Var;
                }
            }
        }
        return (g0) g0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h0.f73336a;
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
        return Objects.equals(obj, ExptChangeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g0.class.getName());
    }
}
