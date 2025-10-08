package uq1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f374821d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object objDa = this.f374821d;
        if (objDa == null) {
            synchronized (this) {
                objDa = this.f374821d;
                if (objDa == null) {
                    objDa = k.da();
                    this.f374821d = objDa;
                }
            }
        }
        return (k) objDa;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return l.f374818a;
            case "creator":
                return k.class;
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
        return "provider ".concat(k.class.getName());
    }
}
