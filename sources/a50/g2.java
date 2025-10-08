package a50;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum g2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1135d = null;

    g2() {
    }

    @Override // zq.q
    public Object get() {
        Object e2Var = this.f1135d;
        if (e2Var == null) {
            synchronized (this) {
                e2Var = this.f1135d;
                if (e2Var == null) {
                    e2Var = new e2();
                    this.f1135d = e2Var;
                }
            }
        }
        return (e2) e2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f2.f1131a;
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
        return Objects.equals(obj, "sysmsgtemplate");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e2.class.getName());
    }
}
