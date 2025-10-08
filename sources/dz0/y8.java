package dz0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum y8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217535d = null;

    y8() {
    }

    @Override // zq.q
    public Object get() {
        Object w8Var = this.f217535d;
        if (w8Var == null) {
            synchronized (this) {
                w8Var = this.f217535d;
                if (w8Var == null) {
                    w8Var = new w8();
                    this.f217535d = w8Var;
                }
            }
        }
        return (w8) w8Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return x8.f217511a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w8.class.getName());
    }
}
