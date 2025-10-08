package tb3;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum l implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f363021d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f363021d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f363021d;
                if (kVar == null) {
                    kVar = new k();
                    this.f363021d = kVar;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
