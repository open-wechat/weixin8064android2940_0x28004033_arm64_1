package v01;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f377714d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f377714d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f377714d;
                if (pVar == null) {
                    pVar = new p();
                    this.f377714d = pVar;
                }
            }
        }
        return (p) pVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return q.f377710a;
            case "onProcess":
                return r.f377711a;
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
        return "provider ".concat(p.class.getName());
    }
}
