package com.tencent.mm.pluginsdk.model.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum z2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178932d = null;

    z2() {
    }

    @Override // zq.q
    public Object get() {
        Object x2Var = this.f178932d;
        if (x2Var == null) {
            synchronized (this) {
                x2Var = this.f178932d;
                if (x2Var == null) {
                    x2Var = new x2();
                    this.f178932d = x2Var;
                }
            }
        }
        return (x2) x2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return y2.f178920a;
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
        return "provider ".concat(x2.class.getName());
    }
}
