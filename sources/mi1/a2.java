package mi1;

import com.tencent.mm.autogen.events.OnStartPageLifecycleMonitorEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305369d = null;

    a2() {
    }

    @Override // zq.q
    public Object get() {
        Object y1Var = this.f305369d;
        if (y1Var == null) {
            synchronized (this) {
                y1Var = this.f305369d;
                if (y1Var == null) {
                    y1Var = new y1();
                    this.f305369d = y1Var;
                }
            }
        }
        return (y1) y1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z1.f305445a;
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
        return Objects.equals(obj, OnStartPageLifecycleMonitorEvent.class);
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
