package aw0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum f3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f9758d = null;

    f3() {
    }

    @Override // zq.q
    public Object get() {
        Object e3Var = this.f9758d;
        if (e3Var == null) {
            synchronized (this) {
                e3Var = this.f9758d;
                if (e3Var == null) {
                    e3Var = new e3();
                    this.f9758d = e3Var;
                }
            }
        }
        return (e3) e3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return Objects.equals(obj, 43) || Objects.equals(obj, 44) || Objects.equals(obj, 62) || Objects.equals(obj, 486539313);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e3.class.getName());
    }
}
