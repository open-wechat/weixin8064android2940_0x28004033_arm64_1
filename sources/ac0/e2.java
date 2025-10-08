package ac0;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2207d = null;

    e2() {
    }

    @Override // zq.q
    public Object get() {
        Object c2Var = this.f2207d;
        if (c2Var == null) {
            synchronized (this) {
                c2Var = this.f2207d;
                if (c2Var == null) {
                    c2Var = new c2();
                    this.f2207d = c2Var;
                }
            }
        }
        return (c2) c2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d2.f2201a;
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
        return Objects.equals(obj, DynamicConfigUpdatedEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c2.class.getName());
    }
}
