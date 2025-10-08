package cv;

import com.tencent.mm.autogen.events.ExptChangeEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f206368d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object n0Var = this.f206368d;
        if (n0Var == null) {
            synchronized (this) {
                n0Var = this.f206368d;
                if (n0Var == null) {
                    n0Var = new n0();
                    this.f206368d = n0Var;
                }
            }
        }
        return (n0) n0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x0.f206360a;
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
        return Objects.equals(obj, ExptChangeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n0.class.getName());
    }
}
