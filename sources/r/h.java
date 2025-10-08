package r;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes15.dex */
public enum h implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f341270d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f341270d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f341270d;
                if (gVar == null) {
                    gVar = new g();
                    this.f341270d = gVar;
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
        return Objects.equals(obj, 64);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g.class.getName());
    }
}
