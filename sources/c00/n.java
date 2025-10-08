package c00;

import com.tencent.mm.autogen.events.FcmUnRegisterEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f18945d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f18945d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f18945d;
                if (lVar == null) {
                    lVar = new l();
                    this.f18945d = lVar;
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
                return m.f18942a;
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
        return Objects.equals(obj, FcmUnRegisterEvent.class);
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
