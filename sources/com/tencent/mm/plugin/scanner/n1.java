package com.tencent.mm.plugin.scanner;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f149798d = null;

    n1() {
    }

    @Override // zq.q
    public Object get() {
        Object l1Var = this.f149798d;
        if (l1Var == null) {
            synchronized (this) {
                l1Var = this.f149798d;
                if (l1Var == null) {
                    l1Var = new l1();
                    this.f149798d = l1Var;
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
                return m1.f149428a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l1.class.getName());
    }
}
