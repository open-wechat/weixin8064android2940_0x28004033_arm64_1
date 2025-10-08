package hp;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f263820d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f263820d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f263820d;
                if (fVar == null) {
                    fVar = new f();
                    this.f263820d = fVar;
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
        return Objects.equals(obj, 10002);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f.class.getName());
    }
}
