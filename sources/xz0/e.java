package xz0;

import com.tencent.mm.autogen.events.CheckCanSyncAddrBookEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f428463d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f428463d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f428463d;
                if (cVar == null) {
                    cVar = new c();
                    this.f428463d = cVar;
                }
            }
        }
        return (c) cVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d.f428459a;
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
        return Objects.equals(obj, CheckCanSyncAddrBookEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c.class.getName());
    }
}
