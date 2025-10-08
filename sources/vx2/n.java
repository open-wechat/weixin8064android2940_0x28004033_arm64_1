package vx2;

import java.util.Collections;

/* loaded from: classes.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f387107d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f387107d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f387107d;
                if (mVar == null) {
                    mVar = new m();
                    this.f387107d = mVar;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m.class.getName());
    }
}
