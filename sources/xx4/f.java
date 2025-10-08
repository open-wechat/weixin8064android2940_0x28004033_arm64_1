package xx4;

import zq.q;

/* loaded from: classes.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f428238d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f428238d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f428238d;
                if (eVar == null) {
                    eVar = new e();
                    this.f428238d = eVar;
                }
            }
        }
        return (e) eVar;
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
        return "provider ".concat(e.class.getName());
    }
}
