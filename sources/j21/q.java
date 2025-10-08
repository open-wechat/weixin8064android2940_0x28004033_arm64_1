package j21;

import com.tencent.mm.autogen.events.ANRDetectedEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f276203d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f276203d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f276203d;
                if (oVar == null) {
                    oVar = new o();
                    this.f276203d = oVar;
                }
            }
        }
        return (o) oVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return p.f276200a;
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
        return Objects.equals(obj, ANRDetectedEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o.class.getName());
    }
}
