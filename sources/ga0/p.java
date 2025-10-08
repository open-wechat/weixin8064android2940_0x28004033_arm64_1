package ga0;

import java.util.Objects;
import zq.q;

/* loaded from: classes4.dex */
public enum p implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f236948d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f236948d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f236948d;
                if (nVar == null) {
                    nVar = new n();
                    this.f236948d = nVar;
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
                return o.f236945a;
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
        return Objects.equals(obj, "teenagermodebecomeguardian");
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
