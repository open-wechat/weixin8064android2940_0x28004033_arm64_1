package a15;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum c1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f601d = null;

    c1() {
    }

    @Override // zq.q
    public Object get() {
        Object a1Var = this.f601d;
        if (a1Var == null) {
            synchronized (this) {
                a1Var = this.f601d;
                if (a1Var == null) {
                    a1Var = new a1();
                    this.f601d = a1Var;
                }
            }
        }
        return (a1) a1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return b1.f596a;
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
        return "provider ".concat(a1.class.getName());
    }
}
