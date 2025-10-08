package ca1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum f1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21146d = null;

    f1() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f21146d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f21146d;
                if (obj == null) {
                    obj = d1.INSTANCE;
                    this.f21146d = obj;
                }
            }
        }
        return (d1) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e1.f21133a;
            case "creator":
                return d1.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "weapp_pushmsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d1.class.getName());
    }
}
