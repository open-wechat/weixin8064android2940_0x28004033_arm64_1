package com.tencent.mm.pluginsdk.model;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum a2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178567d = null;

    a2() {
    }

    @Override // zq.q
    public Object get() {
        Object y1Var = this.f178567d;
        if (y1Var == null) {
            synchronized (this) {
                y1Var = this.f178567d;
                if (y1Var == null) {
                    y1Var = new y1();
                    this.f178567d = y1Var;
                }
            }
        }
        return (y1) y1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return z1.f179209a;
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
        return "provider ".concat(y1.class.getName());
    }
}
