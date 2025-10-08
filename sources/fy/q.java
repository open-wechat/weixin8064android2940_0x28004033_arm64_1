package fy;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f234022d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f234022d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f234022d;
                if (nVar == null) {
                    nVar = new n();
                    this.f234022d = nVar;
                }
            }
        }
        return (n) nVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return o.f234018a;
            case "onProcess":
                return p.f234019a;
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
        return "provider ".concat(n.class.getName());
    }
}
