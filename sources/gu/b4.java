package gu;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f255877d = null;

    b4() {
    }

    @Override // zq.q
    public Object get() {
        Object z3Var = this.f255877d;
        if (z3Var == null) {
            synchronized (this) {
                z3Var = this.f255877d;
                if (z3Var == null) {
                    z3Var = new z3();
                    this.f255877d = z3Var;
                }
            }
        }
        return (z3) z3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return a4.f255865a;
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
        return "provider ".concat(z3.class.getName());
    }
}
