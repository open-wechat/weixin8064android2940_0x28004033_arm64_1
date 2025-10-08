package com.tencent.mm.pluginsdk.model.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum b1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178616d = null;

    b1() {
    }

    @Override // zq.q
    public Object get() {
        Object z0Var = this.f178616d;
        if (z0Var == null) {
            synchronized (this) {
                z0Var = this.f178616d;
                if (z0Var == null) {
                    z0Var = new z0();
                    this.f178616d = z0Var;
                }
            }
        }
        return (z0) z0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return a1.f178598a;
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
        return "provider ".concat(z0.class.getName());
    }
}
