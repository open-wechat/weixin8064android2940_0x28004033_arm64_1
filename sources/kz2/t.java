package kz2;

import java.util.Collections;

/* loaded from: classes.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f294677d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f294677d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f294677d;
                if (rVar == null) {
                    rVar = new r();
                    this.f294677d = rVar;
                }
            }
        }
        return (r) rVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return s.f294674a;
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
        return "provider ".concat(r.class.getName());
    }
}
