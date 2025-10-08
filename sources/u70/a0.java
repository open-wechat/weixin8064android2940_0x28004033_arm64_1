package u70;

import java.util.Objects;

/* loaded from: classes.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f370421d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f370421d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f370421d;
                if (yVar == null) {
                    yVar = new y();
                    this.f370421d = yVar;
                }
            }
        }
        return (y) yVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z.f370705a;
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
        return Objects.equals(obj, "link_recommend_remark_url");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y.class.getName());
    }
}
