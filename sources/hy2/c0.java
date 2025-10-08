package hy2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f265626d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f265626d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f265626d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f265626d = a0Var;
                }
            }
        }
        return (a0) a0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return b0.f265623a;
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
        return "provider ".concat(a0.class.getName());
    }
}
