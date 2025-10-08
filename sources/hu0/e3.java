package hu0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f264915d = null;

    e3() {
    }

    @Override // zq.q
    public Object get() {
        Object c3Var = this.f264915d;
        if (c3Var == null) {
            synchronized (this) {
                c3Var = this.f264915d;
                if (c3Var == null) {
                    c3Var = new c3();
                    this.f264915d = c3Var;
                }
            }
        }
        return (c3) c3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return d3.f264889a;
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
        return "provider ".concat(c3.class.getName());
    }
}
