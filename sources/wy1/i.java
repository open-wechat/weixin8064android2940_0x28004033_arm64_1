package wy1;

import java.util.Collections;

/* loaded from: classes.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f418118d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f418118d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f418118d;
                if (hVar == null) {
                    hVar = new h();
                    this.f418118d = hVar;
                }
            }
        }
        return (h) hVar;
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
        return "provider ".concat(h.class.getName());
    }
}
