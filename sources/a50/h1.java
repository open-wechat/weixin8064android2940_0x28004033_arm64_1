package a50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum h1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1141d = null;

    h1() {
    }

    @Override // zq.q
    public Object get() {
        Object f1Var = this.f1141d;
        if (f1Var == null) {
            synchronized (this) {
                f1Var = this.f1141d;
                if (f1Var == null) {
                    f1Var = new f1();
                    this.f1141d = f1Var;
                }
            }
        }
        return (f1) f1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g1.f1132a;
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
        return Objects.equals(obj, "tmpl_type_chatroom_finder");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f1.class.getName());
    }
}
