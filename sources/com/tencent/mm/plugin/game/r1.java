package com.tencent.mm.plugin.game;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum r1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f132200d = null;

    r1() {
    }

    @Override // zq.q
    public Object get() {
        Object p1Var = this.f132200d;
        if (p1Var == null) {
            synchronized (this) {
                p1Var = this.f132200d;
                if (p1Var == null) {
                    p1Var = new p1();
                    this.f132200d = p1Var;
                }
            }
        }
        return (p1) p1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return q1.f132195a;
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
        return "provider ".concat(p1.class.getName());
    }
}
