package mi1;

import com.tencent.mm.autogen.events.OnActivityResumeEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305405d = null;

    l1() {
    }

    @Override // zq.q
    public Object get() {
        Object k1Var = this.f305405d;
        if (k1Var == null) {
            synchronized (this) {
                k1Var = this.f305405d;
                if (k1Var == null) {
                    k1Var = new k1();
                    this.f305405d = k1Var;
                }
            }
        }
        return (k1) k1Var;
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
        return Objects.equals(obj, OnActivityResumeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k1.class.getName());
    }
}
