package dz0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217333d = null;

    q1() {
    }

    @Override // zq.q
    public Object get() {
        Object o1Var = this.f217333d;
        if (o1Var == null) {
            synchronized (this) {
                o1Var = this.f217333d;
                if (o1Var == null) {
                    o1Var = new o1();
                    this.f217333d = o1Var;
                }
            }
        }
        return (o1) o1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return p1.f217317a;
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
        return "provider ".concat(o1.class.getName());
    }
}
