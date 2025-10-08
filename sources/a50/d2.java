package a50;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum d2 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f1123d = null;

    d2() {
    }

    @Override // zq.q
    public Object get() {
        Object b2Var = this.f1123d;
        if (b2Var == null) {
            synchronized (this) {
                b2Var = this.f1123d;
                if (b2Var == null) {
                    b2Var = new b2();
                    this.f1123d = b2Var;
                }
            }
        }
        return (b2) b2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c2.f1116a;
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
        return Objects.equals(obj, "tmpl_type_ecs_jump_info");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b2.class.getName());
    }
}
