package fn3;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f232238d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f232238d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f232238d;
                if (oVar == null) {
                    oVar = new o();
                    this.f232238d = oVar;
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
                return p.f232235a;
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
        return Objects.equals(obj, CheckResUpdateCacheFileEvent.class);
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
