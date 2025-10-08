package h90;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f260117d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object w0Var = this.f260117d;
        if (w0Var == null) {
            synchronized (this) {
                w0Var = this.f260117d;
                if (w0Var == null) {
                    w0Var = new w0();
                    this.f260117d = w0Var;
                }
            }
        }
        return (w0) w0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return x0.f260113a;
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
        return "provider ".concat(w0.class.getName());
    }
}
