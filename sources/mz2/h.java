package mz2;

import java.util.Collections;
import zq.q;

/* loaded from: classes4.dex */
public enum h implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f307838d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f307838d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f307838d;
                if (gVar == null) {
                    gVar = new g();
                    this.f307838d = gVar;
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
