package fj1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f229654d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f229654d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f229654d;
                if (aVar == null) {
                    aVar = new a();
                    this.f229654d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return b.f229648a;
            case "onProcess":
                return c.f229651a;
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
        return "provider ".concat(a.class.getName());
    }
}
