package ep1;

import com.tencent.mm.autogen.events.UniPcPayUseCaseEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f222812d = null;

    n2() {
    }

    @Override // zq.q
    public Object get() {
        Object m2Var = this.f222812d;
        if (m2Var == null) {
            synchronized (this) {
                m2Var = this.f222812d;
                if (m2Var == null) {
                    m2Var = new m2();
                    this.f222812d = m2Var;
                }
            }
        }
        return (m2) m2Var;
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
        return Objects.equals(obj, UniPcPayUseCaseEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m2.class.getName());
    }
}
