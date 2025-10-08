package ae3;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum p implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2732d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f2732d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f2732d;
                if (nVar == null) {
                    nVar = new n();
                    this.f2732d = nVar;
                }
            }
        }
        return (n) nVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return o.f2729a;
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
        return Objects.equals(obj, CheckResUpdateCacheFileEvent.class) || Objects.equals(obj, 721);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n.class.getName());
    }
}
