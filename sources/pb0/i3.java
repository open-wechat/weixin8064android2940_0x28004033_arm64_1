package pb0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326275d = null;

    i3() {
    }

    @Override // zq.q
    public Object get() {
        Object g3Var = this.f326275d;
        if (g3Var == null) {
            synchronized (this) {
                g3Var = this.f326275d;
                if (g3Var == null) {
                    g3Var = new g3();
                    this.f326275d = g3Var;
                }
            }
        }
        return (g3) g3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h3.f326272a;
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
        return "provider ".concat(g3.class.getName());
    }
}
