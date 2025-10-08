package ot0;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f322203d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f322203d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f322203d;
                if (fVar == null) {
                    fVar = new f();
                    this.f322203d = fVar;
                }
            }
        }
        return (f) fVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g.f322200a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, -1879048184);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f.class.getName());
    }
}
