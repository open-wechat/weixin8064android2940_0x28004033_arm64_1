package sz;

import com.tencent.mm.autogen.events.ManualAuthEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359681d = null;

    q0() {
    }

    @Override // zq.q
    public Object get() {
        Object o0Var = this.f359681d;
        if (o0Var == null) {
            synchronized (this) {
                o0Var = this.f359681d;
                if (o0Var == null) {
                    o0Var = new o0();
                    this.f359681d = o0Var;
                }
            }
        }
        return (o0) o0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return p0.f359678a;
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
        return "provider ".concat(o0.class.getName());
    }
}
