package ak;

import com.tencent.mm.autogen.events.ExtVoiceMsgIdToFileNameEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f4068d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f4068d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f4068d;
                if (tVar == null) {
                    tVar = new t();
                    this.f4068d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u.f4065a;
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
        return Objects.equals(obj, ExtVoiceMsgIdToFileNameEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
