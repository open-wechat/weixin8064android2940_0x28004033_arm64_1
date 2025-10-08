package nt0;

import java.util.Objects;

/* loaded from: classes4.dex */
public enum ta implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314477d = null;

    ta() {
    }

    @Override // zq.q
    public Object get() {
        Object raVar = this.f314477d;
        if (raVar == null) {
            synchronized (this) {
                raVar = this.f314477d;
                if (raVar == null) {
                    raVar = new ra();
                    this.f314477d = raVar;
                }
            }
        }
        return (ra) raVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return sa.f314459a;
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
        return Objects.equals(obj, 41);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(ra.class.getName());
    }
}
