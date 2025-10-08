package mi1;

import com.tencent.mm.autogen.events.OnFragmentPauseEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305423d = null;

    r1() {
    }

    @Override // zq.q
    public Object get() {
        Object q1Var = this.f305423d;
        if (q1Var == null) {
            synchronized (this) {
                q1Var = this.f305423d;
                if (q1Var == null) {
                    q1Var = new q1();
                    this.f305423d = q1Var;
                }
            }
        }
        return (q1) q1Var;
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
        return Objects.equals(obj, OnFragmentPauseEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q1.class.getName());
    }
}
