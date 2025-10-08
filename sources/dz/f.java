package dz;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217047d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f217047d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f217047d;
                if (aVar == null) {
                    aVar = new a();
                    this.f217047d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e.f217044a;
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
        return "provider ".concat(a.class.getName());
    }
}
