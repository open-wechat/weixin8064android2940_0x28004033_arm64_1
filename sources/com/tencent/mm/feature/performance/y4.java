package com.tencent.mm.feature.performance;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum y4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63835d = null;

    y4() {
    }

    @Override // zq.q
    public Object get() {
        Object w4Var = this.f63835d;
        if (w4Var == null) {
            synchronized (this) {
                w4Var = this.f63835d;
                if (w4Var == null) {
                    w4Var = new w4();
                    this.f63835d = w4Var;
                }
            }
        }
        return (w4) w4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return x4.f63830a;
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
        return "provider ".concat(w4.class.getName());
    }
}
