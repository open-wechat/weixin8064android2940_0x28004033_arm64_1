package b50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum a1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12546d = null;

    a1() {
    }

    @Override // zq.q
    public Object get() {
        Object y0Var = this.f12546d;
        if (y0Var == null) {
            synchronized (this) {
                y0Var = this.f12546d;
                if (y0Var == null) {
                    y0Var = new y0();
                    this.f12546d = y0Var;
                }
            }
        }
        return (y0) y0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z0.f12620a;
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
        return Objects.equals(obj, "link_jump_chat");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y0.class.getName());
    }
}
