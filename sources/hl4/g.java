package hl4;

import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f263218d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f263218d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f263218d;
                if (eVar == null) {
                    eVar = new e();
                    this.f263218d = eVar;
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
                return f.f263215a;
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
        return Objects.equals(obj, "labs1de6f3");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e.class.getName());
    }
}
