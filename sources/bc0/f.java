package bc0;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f14149d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f14149d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f14149d;
                if (eVar == null) {
                    eVar = new e();
                    this.f14149d = eVar;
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
