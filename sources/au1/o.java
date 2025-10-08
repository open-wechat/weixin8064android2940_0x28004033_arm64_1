package au1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f9279d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f9279d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f9279d;
                if (lVar == null) {
                    lVar = new l();
                    this.f9279d = lVar;
                }
            }
        }
        return (l) lVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return m.f9275a;
            case "onProcess":
                return n.f9276a;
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
        return "provider ".concat(l.class.getName());
    }
}
