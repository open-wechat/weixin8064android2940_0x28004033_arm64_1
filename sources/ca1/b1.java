package ca1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum b1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21120d = null;

    b1() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f21120d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f21120d;
                if (obj == null) {
                    obj = z0.INSTANCE;
                    this.f21120d = obj;
                }
            }
        }
        return (z0) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a1.f21114a;
            case "creator":
                return z0.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "PCWxaLaunchNotify");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z0.class.getName());
    }
}
