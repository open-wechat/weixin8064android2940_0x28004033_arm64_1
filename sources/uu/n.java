package uu;

import zq.q;

/* loaded from: classes.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375656d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f375656d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f375656d;
                if (mVar == null) {
                    mVar = new m();
                    this.f375656d = mVar;
                }
            }
        }
        return (m) mVar;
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
        return "provider ".concat(m.class.getName());
    }
}
