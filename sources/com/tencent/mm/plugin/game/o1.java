package com.tencent.mm.plugin.game;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum o1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f132165d = null;

    o1() {
    }

    @Override // zq.q
    public Object get() {
        Object m1Var = this.f132165d;
        if (m1Var == null) {
            synchronized (this) {
                m1Var = this.f132165d;
                if (m1Var == null) {
                    m1Var = new m1();
                    this.f132165d = m1Var;
                }
            }
        }
        return (m1) m1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n1.f132159a;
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
        return "provider ".concat(m1.class.getName());
    }
}
