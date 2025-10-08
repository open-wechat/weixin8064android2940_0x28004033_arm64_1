package px0;

import java.util.Objects;
import zq.q;

/* loaded from: classes4.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f331634d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f331634d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f331634d;
                if (lVar == null) {
                    lVar = new l();
                    this.f331634d = lVar;
                }
            }
        }
        return (l) lVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return m.f331631a;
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
        return Objects.equals(obj, "SendMsgFailed");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l.class.getName());
    }
}
