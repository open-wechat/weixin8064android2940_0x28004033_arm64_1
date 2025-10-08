package eq3;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum j0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f223145d = null;

    j0() {
    }

    @Override // zq.q
    public Object get() {
        Object h0Var = this.f223145d;
        if (h0Var == null) {
            synchronized (this) {
                h0Var = this.f223145d;
                if (h0Var == null) {
                    h0Var = new h0();
                    this.f223145d = h0Var;
                }
            }
        }
        return (h0) h0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return i0.f223141a;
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
        return "provider ".concat(h0.class.getName());
    }
}
