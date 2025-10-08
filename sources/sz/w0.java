package sz;

import com.tencent.mm.autogen.events.SystemUpgradeFromExptEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359694d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object u0Var = this.f359694d;
        if (u0Var == null) {
            synchronized (this) {
                u0Var = this.f359694d;
                if (u0Var == null) {
                    u0Var = new u0();
                    this.f359694d = u0Var;
                }
            }
        }
        return (u0) u0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v0.f359691a;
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
        return Objects.equals(obj, SystemUpgradeFromExptEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u0.class.getName());
    }
}
