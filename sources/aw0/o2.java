package aw0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f9862d = null;

    o2() {
    }

    @Override // zq.q
    public Object get() {
        Object m2Var = this.f9862d;
        if (m2Var == null) {
            synchronized (this) {
                m2Var = this.f9862d;
                if (m2Var == null) {
                    m2Var = new m2();
                    this.f9862d = m2Var;
                }
            }
        }
        return (m2) m2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n2.f9829a;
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
        return "provider ".concat(m2.class.getName());
    }
}
