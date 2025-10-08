package u75;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum r6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f371158d = null;

    r6() {
    }

    @Override // zq.q
    public Object get() {
        Object p6Var = this.f371158d;
        if (p6Var == null) {
            synchronized (this) {
                p6Var = this.f371158d;
                if (p6Var == null) {
                    p6Var = new p6();
                    this.f371158d = p6Var;
                }
            }
        }
        return (p6) p6Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return q6.f371139a;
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
        return Objects.equals(obj, 15);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p6.class.getName());
    }
}
