package vt;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f385949d = null;

    o0() {
    }

    @Override // zq.q
    public Object get() {
        Object m0Var = this.f385949d;
        if (m0Var == null) {
            synchronized (this) {
                m0Var = this.f385949d;
                if (m0Var == null) {
                    m0Var = new m0();
                    this.f385949d = m0Var;
                }
            }
        }
        return (m0) m0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n0.f385944a;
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
        return "provider ".concat(m0.class.getName());
    }
}
