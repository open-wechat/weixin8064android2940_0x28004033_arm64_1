package pa4;

import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum h0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326201d = null;

    h0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f326201d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f326201d;
                if (obj == null) {
                    obj = e0.f326186d;
                    this.f326201d = obj;
                }
            }
        }
        return (e0) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g0.f326197a;
            case "creator":
                return f0.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, ConfigUpdatedEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e0.class.getName());
    }
}
