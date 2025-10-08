package sg1;

import com.tencent.mm.autogen.events.AccountExpiredEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum p implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f355902d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f355902d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f355902d;
                if (nVar == null) {
                    nVar = new n();
                    this.f355902d = nVar;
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
                return o.f355890a;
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
        return Objects.equals(obj, AccountExpiredEvent.class);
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
