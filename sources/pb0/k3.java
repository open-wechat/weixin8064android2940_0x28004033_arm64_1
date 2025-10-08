package pb0;

import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum k3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326284d = null;

    k3() {
    }

    @Override // zq.q
    public Object get() {
        Object j3Var = this.f326284d;
        if (j3Var == null) {
            synchronized (this) {
                j3Var = this.f326284d;
                if (j3Var == null) {
                    j3Var = new j3();
                    this.f326284d = j3Var;
                }
            }
        }
        return (j3) j3Var;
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
        return Objects.equals(obj, WalletQueryHbStatusEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j3.class.getName());
    }
}
