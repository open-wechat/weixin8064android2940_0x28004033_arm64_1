package kc3;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f288391d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f288391d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f288391d;
                if (mVar == null) {
                    mVar = new m();
                    this.f288391d = mVar;
                }
            }
        }
        return (m) mVar;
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
        return Objects.equals(obj, "newtips");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m.class.getName());
    }
}
