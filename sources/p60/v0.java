package p60;

import com.tencent.mm.autogen.events.OpenIMSyncEvent;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum v0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f324573d = null;

    v0() {
    }

    @Override // zq.q
    public Object get() {
        Object t0Var = this.f324573d;
        if (t0Var == null) {
            synchronized (this) {
                t0Var = this.f324573d;
                if (t0Var == null) {
                    t0Var = new t0();
                    this.f324573d = t0Var;
                }
            }
        }
        return (t0) t0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u0.f324568a;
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
        return Objects.equals(obj, OpenIMSyncEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t0.class.getName());
    }
}
