package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.autogen.events.ActivateEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f86923d = null;

    z1() {
    }

    @Override // zq.q
    public Object get() {
        Object x1Var = this.f86923d;
        if (x1Var == null) {
            synchronized (this) {
                x1Var = this.f86923d;
                if (x1Var == null) {
                    x1Var = new x1();
                    this.f86923d = x1Var;
                }
            }
        }
        return (x1) x1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y1.f86897a;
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
        return Objects.equals(obj, ActivateEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x1.class.getName());
    }
}
