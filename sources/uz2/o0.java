package uz2;

import com.tencent.mm.autogen.events.FinderSyncEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f377088d = null;

    o0() {
    }

    @Override // zq.q
    public Object get() {
        Object n0Var = this.f377088d;
        if (n0Var == null) {
            synchronized (this) {
                n0Var = this.f377088d;
                if (n0Var == null) {
                    n0Var = new n0();
                    this.f377088d = n0Var;
                }
            }
        }
        return (n0) n0Var;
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
        return Objects.equals(obj, FinderSyncEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n0.class.getName());
    }
}
