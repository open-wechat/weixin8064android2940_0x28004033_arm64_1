package xr2;

import com.tencent.mm.autogen.events.ManualAuthEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f427273d = null;

    r0() {
    }

    @Override // zq.q
    public Object get() {
        Object q0Var = this.f427273d;
        if (q0Var == null) {
            synchronized (this) {
                q0Var = this.f427273d;
                if (q0Var == null) {
                    q0Var = new q0();
                    this.f427273d = q0Var;
                }
            }
        }
        return (q0) q0Var;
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
        return Objects.equals(obj, ManualAuthEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q0.class.getName());
    }
}
