package com.tencent.mm.plugin.game;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum u1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f132215d = null;

    u1() {
    }

    @Override // zq.q
    public Object get() {
        Object s1Var = this.f132215d;
        if (s1Var == null) {
            synchronized (this) {
                s1Var = this.f132215d;
                if (s1Var == null) {
                    s1Var = new s1();
                    this.f132215d = s1Var;
                }
            }
        }
        return (s1) s1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return t1.f132206a;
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
        return "provider ".concat(s1.class.getName());
    }
}
