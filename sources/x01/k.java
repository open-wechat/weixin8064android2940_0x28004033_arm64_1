package x01;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum k implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f419136d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f419136d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f419136d;
                if (iVar == null) {
                    iVar = new i();
                    this.f419136d = iVar;
                }
            }
        }
        return (i) iVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return j.f419133a;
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
        return "provider ".concat(i.class.getName());
    }
}
