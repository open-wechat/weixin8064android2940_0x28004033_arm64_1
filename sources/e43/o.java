package e43;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f218493d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f218493d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f218493d;
                if (nVar == null) {
                    nVar = new n();
                    this.f218493d = nVar;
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
                return Collections.EMPTY_LIST;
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
        return Objects.equals(obj, "mallactivity");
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
