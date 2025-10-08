package ax2;

import com.tencent.mm.autogen.events.OnStartPageLifecycleMonitorEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f10272d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f10272d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f10272d;
                if (rVar == null) {
                    rVar = new r();
                    this.f10272d = rVar;
                }
            }
        }
        return (r) rVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s.f10269a;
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
        return "provider ".concat(r.class.getName());
    }
}
