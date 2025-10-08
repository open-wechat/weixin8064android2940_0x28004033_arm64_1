package wy1;

import java.util.Collections;

/* loaded from: classes.dex */
public enum g implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f418115d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f418115d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f418115d;
                if (fVar == null) {
                    fVar = new f();
                    this.f418115d = fVar;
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
