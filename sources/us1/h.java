package us1;

import java.util.Collections;

/* loaded from: classes.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f375363d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f375363d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f375363d;
                if (gVar == null) {
                    gVar = new g();
                    this.f375363d = gVar;
                }
            }
        }
        return (g) gVar;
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
        return "provider ".concat(g.class.getName());
    }
}
