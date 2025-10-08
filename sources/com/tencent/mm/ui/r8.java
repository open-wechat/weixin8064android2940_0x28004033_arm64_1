package com.tencent.mm.ui;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum r8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f196423d = null;

    r8() {
    }

    @Override // zq.q
    public Object get() {
        Object p8Var = this.f196423d;
        if (p8Var == null) {
            synchronized (this) {
                p8Var = this.f196423d;
                if (p8Var == null) {
                    p8Var = new p8();
                    this.f196423d = p8Var;
                }
            }
        }
        return (p8) p8Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return q8.f196384a;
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
        return "provider ".concat(p8.class.getName());
    }
}
