package com.tencent.mm.plugin.fts.logic;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum j3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f129339d = null;

    j3() {
    }

    @Override // zq.q
    public Object get() {
        Object h3Var = this.f129339d;
        if (h3Var == null) {
            synchronized (this) {
                h3Var = this.f129339d;
                if (h3Var == null) {
                    h3Var = new h3();
                    this.f129339d = h3Var;
                }
            }
        }
        return (h3) h3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return i3.f129330a;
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
        return "provider ".concat(h3.class.getName());
    }
}
