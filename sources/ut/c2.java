package ut;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum c2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375468d = null;

    c2() {
    }

    @Override // zq.q
    public Object get() {
        Object a2Var = this.f375468d;
        if (a2Var == null) {
            synchronized (this) {
                a2Var = this.f375468d;
                if (a2Var == null) {
                    a2Var = new a2();
                    this.f375468d = a2Var;
                }
            }
        }
        return (a2) a2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b2.f375456a;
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
        return Objects.equals(obj, "MMBakChatNotify");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a2.class.getName());
    }
}
