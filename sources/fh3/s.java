package fh3;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f229370d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f229370d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f229370d;
                if (rVar == null) {
                    rVar = new r();
                    this.f229370d = rVar;
                }
            }
        }
        return (r) rVar;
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
        return Objects.equals(obj, 12399999);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r.class.getName());
    }
}
