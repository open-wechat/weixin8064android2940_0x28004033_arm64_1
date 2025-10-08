package lh3;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f298189d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f298189d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f298189d;
                if (mVar == null) {
                    mVar = new m();
                    this.f298189d = mVar;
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
