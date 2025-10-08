package ii2;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f270290d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f270290d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f270290d;
                if (vVar == null) {
                    vVar = new v();
                    this.f270290d = vVar;
                }
            }
        }
        return (v) vVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return w.f270287a;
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
        return Objects.equals(obj, "finderliveclosenotifymsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v.class.getName());
    }
}
