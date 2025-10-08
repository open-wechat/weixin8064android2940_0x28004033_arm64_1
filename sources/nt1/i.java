package nt1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314593d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f314593d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f314593d;
                if (gVar == null) {
                    gVar = new g();
                    this.f314593d = gVar;
                }
            }
        }
        return (g) gVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h.f314590a;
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
        return "provider ".concat(g.class.getName());
    }
}
