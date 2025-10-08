package t74;

import com.tencent.mm.autogen.events.FinderRedDotExpirationEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362052d = null;

    g0() {
    }

    @Override // zq.q
    public Object get() {
        Object f0Var = this.f362052d;
        if (f0Var == null) {
            synchronized (this) {
                f0Var = this.f362052d;
                if (f0Var == null) {
                    f0Var = new f0();
                    this.f362052d = f0Var;
                }
            }
        }
        return (f0) f0Var;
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
        return Objects.equals(obj, FinderRedDotExpirationEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f0.class.getName());
    }
}
