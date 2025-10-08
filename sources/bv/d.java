package bv;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f18174d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f18174d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f18174d;
                if (bVar == null) {
                    bVar = new b();
                    this.f18174d = bVar;
                }
            }
        }
        return (b) bVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c.f18168a;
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
        return Objects.equals(obj, "bizlivenotify");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b.class.getName());
    }
}
