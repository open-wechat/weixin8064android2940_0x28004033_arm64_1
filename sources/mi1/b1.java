package mi1;

import com.tencent.mm.autogen.events.OnActivityCreateEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305375d = null;

    b1() {
    }

    @Override // zq.q
    public Object get() {
        Object a1Var = this.f305375d;
        if (a1Var == null) {
            synchronized (this) {
                a1Var = this.f305375d;
                if (a1Var == null) {
                    a1Var = new a1();
                    this.f305375d = a1Var;
                }
            }
        }
        return (a1) a1Var;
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
        return Objects.equals(obj, OnActivityCreateEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a1.class.getName());
    }
}
