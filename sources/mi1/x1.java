package mi1;

import com.tencent.mm.autogen.events.OnStartActivityEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305441d = null;

    x1() {
    }

    @Override // zq.q
    public Object get() {
        Object w1Var = this.f305441d;
        if (w1Var == null) {
            synchronized (this) {
                w1Var = this.f305441d;
                if (w1Var == null) {
                    w1Var = new w1();
                    this.f305441d = w1Var;
                }
            }
        }
        return (w1) w1Var;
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
        return Objects.equals(obj, OnStartActivityEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w1.class.getName());
    }
}
