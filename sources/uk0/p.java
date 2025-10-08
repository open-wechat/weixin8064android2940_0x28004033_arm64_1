package uk0;

import java.util.Objects;
import zq.q;

/* loaded from: classes6.dex */
public enum p implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f373566d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f373566d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f373566d;
                if (mVar == null) {
                    mVar = new m();
                    this.f373566d = mVar;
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
                return n.f373562a;
            case "onProcess":
                return o.f373563a;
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
