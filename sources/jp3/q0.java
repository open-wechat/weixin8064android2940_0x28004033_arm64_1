package jp3;

import java.util.Collections;

/* loaded from: classes.dex */
public enum q0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f281811d = null;

    q0() {
    }

    @Override // zq.q
    public Object get() {
        Object p0Var = this.f281811d;
        if (p0Var == null) {
            synchronized (this) {
                p0Var = this.f281811d;
                if (p0Var == null) {
                    p0Var = new p0();
                    this.f281811d = p0Var;
                }
            }
        }
        return (p0) p0Var;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p0.class.getName());
    }
}
