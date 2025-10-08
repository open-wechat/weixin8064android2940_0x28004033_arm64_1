package a63;

import java.util.Collections;

/* loaded from: classes.dex */
public enum j implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1443d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f1443d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f1443d;
                if (eVar == null) {
                    eVar = new e();
                    this.f1443d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return i.f1440a;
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
        return "provider ".concat(e.class.getName());
    }
}
