package kd3;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum e implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f288514d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f288514d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f288514d;
                if (cVar == null) {
                    cVar = new c();
                    this.f288514d = cVar;
                }
            }
        }
        return (c) cVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d.f288511a;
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
        return Objects.equals(obj, 318767153);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c.class.getName());
    }
}
