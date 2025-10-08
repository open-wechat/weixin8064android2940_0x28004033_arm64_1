package ca3;

import com.tencent.mm.autogen.events.MusicActionEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21318d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f21318d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f21318d;
                if (lVar == null) {
                    lVar = new l();
                    this.f21318d = lVar;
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
                return m.f21315a;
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
        return Objects.equals(obj, MusicActionEvent.class);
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
