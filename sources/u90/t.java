package u90;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f371613d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f371613d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f371613d;
                if (qVar == null) {
                    qVar = new q();
                    this.f371613d = qVar;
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
                return r.f371609a;
            case "onProcess":
                return s.f371610a;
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
        return "provider ".concat(q.class.getName());
    }
}
