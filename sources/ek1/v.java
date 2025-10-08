package ek1;

import java.util.Objects;

/* loaded from: classes.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f221883d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f221883d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f221883d;
                if (tVar == null) {
                    tVar = new t();
                    this.f221883d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u.f221880a;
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
        return Objects.equals(obj, 4208);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
