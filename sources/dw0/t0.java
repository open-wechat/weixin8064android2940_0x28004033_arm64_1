package dw0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f216725d = null;

    t0() {
    }

    @Override // zq.q
    public Object get() {
        Object r0Var = this.f216725d;
        if (r0Var == null) {
            synchronized (this) {
                r0Var = this.f216725d;
                if (r0Var == null) {
                    r0Var = new r0();
                    this.f216725d = r0Var;
                }
            }
        }
        return (r0) r0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return s0.f216718a;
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
        return "provider ".concat(r0.class.getName());
    }
}
