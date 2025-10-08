package es;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f223326d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f223326d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f223326d;
                if (qVar == null) {
                    qVar = new q();
                    this.f223326d = qVar;
                }
            }
        }
        return (q) qVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r.f223323a;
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
        return Objects.equals(obj, Integer.valueOf(w51.d.CTRL_INDEX));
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
