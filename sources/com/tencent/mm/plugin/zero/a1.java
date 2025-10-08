package com.tencent.mm.plugin.zero;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum a1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178406d = null;

    a1() {
    }

    @Override // zq.q
    public Object get() {
        Object y0Var = this.f178406d;
        if (y0Var == null) {
            synchronized (this) {
                y0Var = this.f178406d;
                if (y0Var == null) {
                    y0Var = new y0();
                    this.f178406d = y0Var;
                }
            }
        }
        return (y0) y0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return z0.f178479a;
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
        return "provider ".concat(y0.class.getName());
    }
}
