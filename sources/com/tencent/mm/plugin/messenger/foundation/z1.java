package com.tencent.mm.plugin.messenger.foundation;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum z1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139967d = null;

    z1() {
    }

    @Override // zq.q
    public Object get() {
        Object x1Var = this.f139967d;
        if (x1Var == null) {
            synchronized (this) {
                x1Var = this.f139967d;
                if (x1Var == null) {
                    x1Var = new x1();
                    this.f139967d = x1Var;
                }
            }
        }
        return (x1) x1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return y1.f139961a;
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
        return "provider ".concat(x1.class.getName());
    }
}
