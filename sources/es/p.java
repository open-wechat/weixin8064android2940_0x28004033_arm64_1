package es;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum p implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f223322d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f223322d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f223322d;
                if (oVar == null) {
                    oVar = new o();
                    this.f223322d = oVar;
                }
            }
        }
        return (o) oVar;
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
        return "provider ".concat(o.class.getName());
    }
}
