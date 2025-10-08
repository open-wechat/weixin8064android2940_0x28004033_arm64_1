package com.tencent.mm.modelimage;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f66905d = null;

    e2() {
    }

    @Override // zq.q
    public Object get() {
        Object c2Var = this.f66905d;
        if (c2Var == null) {
            synchronized (this) {
                c2Var = this.f66905d;
                if (c2Var == null) {
                    c2Var = new c2();
                    this.f66905d = c2Var;
                }
            }
        }
        return (c2) c2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return d2.f66870a;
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
        return "provider ".concat(c2.class.getName());
    }
}
