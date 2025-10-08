package ak;

import com.tencent.mm.autogen.events.ExtPlayerEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f4035d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f4035d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f4035d;
                if (gVar == null) {
                    gVar = new g();
                    this.f4035d = gVar;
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
                return h.f4030a;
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
        return Objects.equals(obj, ExtPlayerEvent.class);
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
