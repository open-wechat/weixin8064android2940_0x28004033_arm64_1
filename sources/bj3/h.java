package bj3;

import zq.q;

/* loaded from: classes.dex */
public enum h implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f16524d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f16524d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f16524d;
                if (gVar == null) {
                    gVar = new g();
                    this.f16524d = gVar;
                }
            }
        }
        return (g) gVar;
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
        return "provider ".concat(g.class.getName());
    }
}
