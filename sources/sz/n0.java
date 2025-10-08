package sz;

import com.tencent.mm.autogen.events.KvReportEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359676d = null;

    n0() {
    }

    @Override // zq.q
    public Object get() {
        Object l0Var = this.f359676d;
        if (l0Var == null) {
            synchronized (this) {
                l0Var = this.f359676d;
                if (l0Var == null) {
                    l0Var = new l0();
                    this.f359676d = l0Var;
                }
            }
        }
        return (l0) l0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return m0.f359671a;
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
        return Objects.equals(obj, KvReportEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l0.class.getName());
    }
}
