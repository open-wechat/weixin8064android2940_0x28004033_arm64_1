package nx;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314944d = null;

    f1() {
    }

    @Override // zq.q
    public Object get() {
        Object d1Var = this.f314944d;
        if (d1Var == null) {
            synchronized (this) {
                d1Var = this.f314944d;
                if (d1Var == null) {
                    d1Var = new d1();
                    this.f314944d = d1Var;
                }
            }
        }
        return (d1) d1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e1.f314935a;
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
        return "provider ".concat(d1.class.getName());
    }
}
