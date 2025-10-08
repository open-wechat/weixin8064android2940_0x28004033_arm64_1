package xo3;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum c implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f425740d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f425740d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f425740d;
                if (aVar == null) {
                    aVar = new a();
                    this.f425740d = aVar;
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
                return b.f425737a;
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
        return "provider ".concat(a.class.getName());
    }
}
