package gz0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f257103d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f257103d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f257103d;
                if (eVar == null) {
                    eVar = new e();
                    this.f257103d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
