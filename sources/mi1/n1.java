package mi1;

import com.tencent.mm.autogen.events.OnActivityStopEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305411d = null;

    n1() {
    }

    @Override // zq.q
    public Object get() {
        Object m1Var = this.f305411d;
        if (m1Var == null) {
            synchronized (this) {
                m1Var = this.f305411d;
                if (m1Var == null) {
                    m1Var = new m1();
                    this.f305411d = m1Var;
                }
            }
        }
        return (m1) m1Var;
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
        return Objects.equals(obj, OnActivityStopEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m1.class.getName());
    }
}
