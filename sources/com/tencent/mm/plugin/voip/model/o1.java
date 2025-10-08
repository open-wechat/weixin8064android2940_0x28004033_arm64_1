package com.tencent.mm.plugin.voip.model;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum o1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f166723d = null;

    o1() {
    }

    @Override // zq.q
    public Object get() {
        Object n1Var = this.f166723d;
        if (n1Var == null) {
            synchronized (this) {
                n1Var = this.f166723d;
                if (n1Var == null) {
                    n1Var = new n1();
                    this.f166723d = n1Var;
                }
            }
        }
        return (n1) n1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 50);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n1.class.getName());
    }
}
