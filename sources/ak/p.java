package ak;

import com.tencent.mm.autogen.events.ExtSimpleRecordEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum p implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f4055d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f4055d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f4055d;
                if (nVar == null) {
                    nVar = new n();
                    this.f4055d = nVar;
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
                return o.f4052a;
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
        return Objects.equals(obj, ExtSimpleRecordEvent.class);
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
