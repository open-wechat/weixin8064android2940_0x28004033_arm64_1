package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum j5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62932d = null;

    j5() {
    }

    @Override // zq.q
    public Object get() {
        Object h5Var = this.f62932d;
        if (h5Var == null) {
            synchronized (this) {
                h5Var = this.f62932d;
                if (h5Var == null) {
                    h5Var = new h5();
                    this.f62932d = h5Var;
                }
            }
        }
        return (h5) h5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return i5.f62908a;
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
        return "provider ".concat(h5.class.getName());
    }
}
