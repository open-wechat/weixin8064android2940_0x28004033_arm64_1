package wy2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f418131d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f418131d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f418131d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f418131d = a0Var;
                }
            }
        }
        return (a0) a0Var;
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
        return Objects.equals(obj, "WeChatOutMsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a0.class.getName());
    }
}
