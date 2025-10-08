package qi4;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f337476d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f337476d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f337476d;
                if (hVar == null) {
                    hVar = new h();
                    this.f337476d = hVar;
                }
            }
        }
        return (h) hVar;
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
        return Objects.equals(obj, 30);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h.class.getName());
    }
}
