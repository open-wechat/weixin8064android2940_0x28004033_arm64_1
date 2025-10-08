package af3;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes4.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2907d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f2907d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f2907d;
                if (kVar == null) {
                    kVar = new k();
                    this.f2907d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l.f2904a;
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
        return Objects.equals(obj, AggressiveCleanCacheEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
