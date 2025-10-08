package h74;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f259725d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f259725d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f259725d;
                if (xVar == null) {
                    xVar = new x();
                    this.f259725d = xVar;
                }
            }
        }
        return (x) xVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return y.f259722a;
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return "provider ".concat(x.class.getName());
    }
}
