package jx0;

import zq.q;

/* loaded from: classes.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f284465d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f284465d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f284465d;
                if (fVar == null) {
                    fVar = new f();
                    this.f284465d = fVar;
                }
            }
        }
        return (f) fVar;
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
        return "provider ".concat(f.class.getName());
    }
}
