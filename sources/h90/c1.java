package h90;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum c1 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f260063d = null;

    c1() {
    }

    @Override // zq.q
    public Object get() {
        Object b1Var = this.f260063d;
        if (b1Var == null) {
            synchronized (this) {
                b1Var = this.f260063d;
                if (b1Var == null) {
                    b1Var = new b1();
                    this.f260063d = b1Var;
                }
            }
        }
        return (b1) b1Var;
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
        return Objects.equals(obj, 302);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b1.class.getName());
    }
}
