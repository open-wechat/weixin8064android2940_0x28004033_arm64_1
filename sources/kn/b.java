package kn;

import zq.q;

/* loaded from: classes.dex */
public enum b implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f291593d = null;

    b() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f291593d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f291593d;
                if (aVar == null) {
                    aVar = new a();
                    this.f291593d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        if (str.equals("creator")) {
            return Void.class;
        }
        return null;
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
        return "provider ".concat(a.class.getName());
    }
}
