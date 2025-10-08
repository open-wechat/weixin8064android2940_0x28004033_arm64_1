package ca1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum v1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21238d = null;

    v1() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f21238d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f21238d;
                if (obj == null) {
                    obj = t1.INSTANCE;
                    this.f21238d = obj;
                }
            }
        }
        return (t1) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u1.f21233a;
            case "creator":
                return t1.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "subscribesysmsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t1.class.getName());
    }
}
