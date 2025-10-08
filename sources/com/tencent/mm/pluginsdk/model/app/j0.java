package com.tencent.mm.pluginsdk.model.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum j0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178701d = null;

    j0() {
    }

    @Override // zq.q
    public Object get() {
        Object h0Var = this.f178701d;
        if (h0Var == null) {
            synchronized (this) {
                h0Var = this.f178701d;
                if (h0Var == null) {
                    h0Var = new h0();
                    this.f178701d = h0Var;
                }
            }
        }
        return (h0) h0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return i0.f178691a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h0.class.getName());
    }
}
