package vu;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f386178d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f386178d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f386178d;
                if (sVar == null) {
                    sVar = new s();
                    this.f386178d = sVar;
                }
            }
        }
        return (s) sVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t.f386175a;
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
        return Objects.equals(obj, "BrandServiceRecommendCard");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s.class.getName());
    }
}
