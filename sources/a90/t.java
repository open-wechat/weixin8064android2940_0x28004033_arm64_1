package a90;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1744d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f1744d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f1744d;
                if (qVar == null) {
                    qVar = new q();
                    this.f1744d = qVar;
                }
            }
        }
        return (q) qVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return r.f1737a;
            case "onProcess":
                return s.f1741a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q.class.getName());
    }
}
