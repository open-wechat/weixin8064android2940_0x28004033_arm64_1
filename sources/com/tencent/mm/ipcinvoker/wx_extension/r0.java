package com.tencent.mm.ipcinvoker.wx_extension;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f64447d = null;

    r0() {
    }

    @Override // zq.q
    public Object get() {
        Object p0Var = this.f64447d;
        if (p0Var == null) {
            synchronized (this) {
                p0Var = this.f64447d;
                if (p0Var == null) {
                    p0Var = new p0();
                    this.f64447d = p0Var;
                }
            }
        }
        return (p0) p0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return q0.f64444a;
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
        return "provider ".concat(p0.class.getName());
    }
}
