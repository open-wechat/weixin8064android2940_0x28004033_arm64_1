package hm1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f263333d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f263333d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f263333d;
                if (kVar == null) {
                    kVar = new k();
                    this.f263333d = kVar;
                }
            }
        }
        return (k) kVar;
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
        return Objects.equals(obj, "carditemmsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
