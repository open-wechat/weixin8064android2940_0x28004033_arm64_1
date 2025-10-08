package m44;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f302509d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f302509d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f302509d;
                if (fVar == null) {
                    fVar = new f();
                    this.f302509d = fVar;
                }
            }
        }
        return (f) fVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return g.f302502a;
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
        return "provider ".concat(f.class.getName());
    }
}
