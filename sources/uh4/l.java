package uh4;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum l implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f373048d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f373048d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f373048d;
                if (kVar == null) {
                    kVar = new k();
                    this.f373048d = kVar;
                }
            }
        }
        return (k) kVar;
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
        return "provider ".concat(k.class.getName());
    }
}
