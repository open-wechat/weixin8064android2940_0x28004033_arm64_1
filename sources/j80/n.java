package j80;

import com.tencent.mm.autogen.events.GetNewContactEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f278501d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f278501d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f278501d;
                if (lVar == null) {
                    lVar = new l();
                    this.f278501d = lVar;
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
                return m.f278498a;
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
        return Objects.equals(obj, GetNewContactEvent.class);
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
