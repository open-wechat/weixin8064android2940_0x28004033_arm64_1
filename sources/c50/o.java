package c50;

import java.util.Objects;

/* loaded from: classes4.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f19616d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f19616d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f19616d;
                if (mVar == null) {
                    mVar = new m();
                    this.f19616d = mVar;
                }
            }
        }
        return (m) mVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n.f19613a;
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
        return Objects.equals(obj, Integer.valueOf(c61.j.CTRL_INDEX));
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m.class.getName());
    }
}
