package st0;

import com.tencent.mm.autogen.events.ActivateEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358837d = null;

    l0() {
    }

    @Override // zq.q
    public Object get() {
        Object j0Var = this.f358837d;
        if (j0Var == null) {
            synchronized (this) {
                j0Var = this.f358837d;
                if (j0Var == null) {
                    j0Var = new j0();
                    this.f358837d = j0Var;
                }
            }
        }
        return (j0) j0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k0.f358832a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, ActivateEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j0.class.getName());
    }
}
