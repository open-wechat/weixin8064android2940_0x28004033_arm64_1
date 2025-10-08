package tl1;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f365422d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f365422d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f365422d;
                if (sVar == null) {
                    sVar = new s();
                    this.f365422d = sVar;
                }
            }
        }
        return (s) sVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return t.f365419a;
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
        return "provider ".concat(s.class.getName());
    }
}
