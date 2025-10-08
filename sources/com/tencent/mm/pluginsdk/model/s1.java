package com.tencent.mm.pluginsdk.model;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum s1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f179147d = null;

    s1() {
    }

    @Override // zq.q
    public Object get() {
        Object q1Var = this.f179147d;
        if (q1Var == null) {
            synchronized (this) {
                q1Var = this.f179147d;
                if (q1Var == null) {
                    q1Var = new q1();
                    this.f179147d = q1Var;
                }
            }
        }
        return (q1) q1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return r1.f179141a;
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
        return "provider ".concat(q1.class.getName());
    }
}
