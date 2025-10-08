package wm1;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum p implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f393566d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f393566d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f393566d;
                if (nVar == null) {
                    nVar = new n();
                    this.f393566d = nVar;
                }
            }
        }
        return (n) nVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return o.f393563a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n.class.getName());
    }
}
