package wy1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f418112d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f418112d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f418112d;
                if (dVar == null) {
                    dVar = new d();
                    this.f418112d = dVar;
                }
            }
        }
        return (d) dVar;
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
        return "provider ".concat(d.class.getName());
    }
}
