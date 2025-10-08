package jp3;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f281820d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object t0Var = this.f281820d;
        if (t0Var == null) {
            synchronized (this) {
                t0Var = this.f281820d;
                if (t0Var == null) {
                    t0Var = new t0();
                    this.f281820d = t0Var;
                }
            }
        }
        return (t0) t0Var;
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
        return Objects.equals(obj, "UseSm4GcmConfig");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t0.class.getName());
    }
}
