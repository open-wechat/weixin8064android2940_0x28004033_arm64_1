package com.tencent.mm.plugin.zero;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178447d = null;

    n0() {
    }

    @Override // zq.q
    public Object get() {
        Object l0Var = this.f178447d;
        if (l0Var == null) {
            synchronized (this) {
                l0Var = this.f178447d;
                if (l0Var == null) {
                    l0Var = new l0();
                    this.f178447d = l0Var;
                }
            }
        }
        return (l0) l0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return m0.f178439a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l0.class.getName());
    }
}
