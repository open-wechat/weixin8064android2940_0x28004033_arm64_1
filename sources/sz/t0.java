package sz;

import com.tencent.mm.autogen.events.ManualAuthEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359688d = null;

    t0() {
    }

    @Override // zq.q
    public Object get() {
        Object r0Var = this.f359688d;
        if (r0Var == null) {
            synchronized (this) {
                r0Var = this.f359688d;
                if (r0Var == null) {
                    r0Var = new r0();
                    this.f359688d = r0Var;
                }
            }
        }
        return (r0) r0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s0.f359684a;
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
        return Objects.equals(obj, ManualAuthEvent.class);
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
