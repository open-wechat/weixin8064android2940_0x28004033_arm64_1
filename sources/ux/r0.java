package ux;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum r0 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f376651d = null;

    r0() {
    }

    @Override // zq.q
    public Object get() {
        Object q0Var = this.f376651d;
        if (q0Var == null) {
            synchronized (this) {
                q0Var = this.f376651d;
                if (q0Var == null) {
                    q0Var = new q0();
                    this.f376651d = q0Var;
                }
            }
        }
        return (q0) q0Var;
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
        return Objects.equals(obj, "mmec_gift_msg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q0.class.getName());
    }
}
