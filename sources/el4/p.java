package el4;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.Collections;

/* loaded from: classes5.dex */
public enum p implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f222010d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f222010d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f222010d;
                if (nVar == null) {
                    nVar = new n(a3.f181960a);
                    this.f222010d = nVar;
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
                return o.f222007a;
            case "creator":
                return n.class;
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
        return "provider ".concat(n.class.getName());
    }
}
