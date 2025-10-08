package dz0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum wa implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217499d = null;

    wa() {
    }

    @Override // zq.q
    public Object get() {
        Object uaVar = this.f217499d;
        if (uaVar == null) {
            synchronized (this) {
                uaVar = this.f217499d;
                if (uaVar == null) {
                    uaVar = new ua();
                    this.f217499d = uaVar;
                }
            }
        }
        return (ua) uaVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return va.f217456a;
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
        return "provider ".concat(ua.class.getName());
    }
}
