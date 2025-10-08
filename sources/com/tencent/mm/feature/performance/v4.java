package com.tencent.mm.feature.performance;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63806d = null;

    v4() {
    }

    @Override // zq.q
    public Object get() {
        Object t4Var = this.f63806d;
        if (t4Var == null) {
            synchronized (this) {
                t4Var = this.f63806d;
                if (t4Var == null) {
                    t4Var = new t4();
                    this.f63806d = t4Var;
                }
            }
        }
        return (t4) t4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return u4.f63796a;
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
        return "provider ".concat(t4.class.getName());
    }
}
