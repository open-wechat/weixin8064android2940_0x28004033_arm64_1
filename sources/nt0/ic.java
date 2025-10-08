package nt0;

import java.util.Objects;

/* loaded from: classes4.dex */
public enum ic implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314270d = null;

    ic() {
    }

    @Override // zq.q
    public Object get() {
        Object gcVar = this.f314270d;
        if (gcVar == null) {
            synchronized (this) {
                gcVar = this.f314270d;
                if (gcVar == null) {
                    gcVar = new gc();
                    this.f314270d = gcVar;
                }
            }
        }
        return (gc) gcVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return hc.f314251a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 9999);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(gc.class.getName());
    }
}
