package ca1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21241d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f21241d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f21241d;
                if (obj == null) {
                    obj = u0.INSTANCE;
                    this.f21241d = obj;
                }
            }
        }
        return (u0) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v0.f21235a;
            case "creator":
                return u0.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "PCWxaJsapiNotify");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u0.class.getName());
    }
}
