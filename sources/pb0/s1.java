package pb0;

import com.tencent.mm.autogen.events.UpdatePackageEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326326d = null;

    s1() {
    }

    @Override // zq.q
    public Object get() {
        Object r1Var = this.f326326d;
        if (r1Var == null) {
            synchronized (this) {
                r1Var = this.f326326d;
                if (r1Var == null) {
                    r1Var = new r1();
                    this.f326326d = r1Var;
                }
            }
        }
        return (r1) r1Var;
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
        return Objects.equals(obj, UpdatePackageEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r1.class.getName());
    }
}
