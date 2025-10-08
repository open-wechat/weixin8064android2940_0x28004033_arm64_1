package k02;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f285352d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f285352d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f285352d;
                if (fVar == null) {
                    fVar = new f();
                    this.f285352d = fVar;
                }
            }
        }
        return (f) fVar;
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
        return "provider ".concat(f.class.getName());
    }
}
