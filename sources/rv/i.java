package rv;

import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f349714d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f349714d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f349714d;
                if (gVar == null) {
                    gVar = new g();
                    this.f349714d = gVar;
                }
            }
        }
        return (g) gVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h.f349711a;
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
        return Objects.equals(obj, DestroyPreloadedWebViewEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g.class.getName());
    }
}
