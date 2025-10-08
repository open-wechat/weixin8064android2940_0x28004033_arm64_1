package h80;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f259763d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f259763d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f259763d;
                if (mVar == null) {
                    mVar = new m();
                    this.f259763d = mVar;
                }
            }
        }
        return (m) mVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n.f259760a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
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
