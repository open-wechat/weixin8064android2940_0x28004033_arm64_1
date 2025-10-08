package da0;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f209362d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f209362d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f209362d;
                if (eVar == null) {
                    eVar = new e();
                    this.f209362d = eVar;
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
