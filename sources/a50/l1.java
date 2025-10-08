package a50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum l1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1160d = null;

    l1() {
    }

    @Override // zq.q
    public Object get() {
        Object j1Var = this.f1160d;
        if (j1Var == null) {
            synchronized (this) {
                j1Var = this.f1160d;
                if (j1Var == null) {
                    j1Var = new j1();
                    this.f1160d = j1Var;
                }
            }
        }
        return (j1) j1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k1.f1154a;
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
        return "provider ".concat(j1.class.getName());
    }
}
