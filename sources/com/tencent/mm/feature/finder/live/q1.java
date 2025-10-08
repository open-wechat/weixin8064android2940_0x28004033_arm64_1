package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum q1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63006d = null;

    q1() {
    }

    @Override // zq.q
    public Object get() {
        Object o1Var = this.f63006d;
        if (o1Var == null) {
            synchronized (this) {
                o1Var = this.f63006d;
                if (o1Var == null) {
                    o1Var = new o1();
                    this.f63006d = o1Var;
                }
            }
        }
        return (o1) o1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return p1.f62997a;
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
        return "provider ".concat(o1.class.getName());
    }
}
