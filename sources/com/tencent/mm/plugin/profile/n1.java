package com.tencent.mm.plugin.profile;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum n1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f144855d = null;

    n1() {
    }

    @Override // zq.q
    public Object get() {
        Object l1Var = this.f144855d;
        if (l1Var == null) {
            synchronized (this) {
                l1Var = this.f144855d;
                if (l1Var == null) {
                    l1Var = new l1();
                    this.f144855d = l1Var;
                }
            }
        }
        return (l1) l1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return m1.f144848a;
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
        return "provider ".concat(l1.class.getName());
    }
}
