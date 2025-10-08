package dv0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f216261d = null;

    a2() {
    }

    @Override // zq.q
    public Object get() {
        Object y1Var = this.f216261d;
        if (y1Var == null) {
            synchronized (this) {
                y1Var = this.f216261d;
                if (y1Var == null) {
                    y1Var = new y1();
                    this.f216261d = y1Var;
                }
            }
        }
        return (y1) y1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return z1.f216469a;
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
        return "provider ".concat(y1.class.getName());
    }
}
