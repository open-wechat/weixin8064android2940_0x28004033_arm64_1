package ge0;

import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum p implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f237687d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f237687d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f237687d;
                if (nVar == null) {
                    nVar = new n();
                    this.f237687d = nVar;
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
                return o.f237684a;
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
        return Objects.equals(obj, PostSyncTaskEvent.class);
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
