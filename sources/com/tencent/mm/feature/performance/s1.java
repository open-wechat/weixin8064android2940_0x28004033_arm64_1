package com.tencent.mm.feature.performance;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63723d = null;

    s1() {
    }

    @Override // zq.q
    public Object get() {
        Object q1Var = this.f63723d;
        if (q1Var == null) {
            synchronized (this) {
                q1Var = this.f63723d;
                if (q1Var == null) {
                    q1Var = new q1();
                    this.f63723d = q1Var;
                }
            }
        }
        return (q1) q1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return r1.f63706a;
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
        return "provider ".concat(q1.class.getName());
    }
}
