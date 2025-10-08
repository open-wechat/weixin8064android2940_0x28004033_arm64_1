package ca1;

import java.util.Objects;

/* loaded from: classes4.dex */
public enum t2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21228d = null;

    t2() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f21228d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f21228d;
                if (obj == null) {
                    obj = r2.INSTANCE;
                    this.f21228d = obj;
                }
            }
        }
        return (r2) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s2.f21220a;
            case "creator":
                return r2.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "WeAppPushCommand");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r2.class.getName());
    }
}
