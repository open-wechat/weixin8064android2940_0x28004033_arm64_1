package mi1;

import com.tencent.mm.autogen.events.OnFragmentResumeEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305429d = null;

    t1() {
    }

    @Override // zq.q
    public Object get() {
        Object s1Var = this.f305429d;
        if (s1Var == null) {
            synchronized (this) {
                s1Var = this.f305429d;
                if (s1Var == null) {
                    s1Var = new s1();
                    this.f305429d = s1Var;
                }
            }
        }
        return (s1) s1Var;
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
        return Objects.equals(obj, OnFragmentResumeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s1.class.getName());
    }
}
