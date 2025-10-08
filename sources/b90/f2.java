package b90;

import com.tencent.mm.autogen.events.ReportTuringOwnerDataEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f13116d = null;

    f2() {
    }

    @Override // zq.q
    public Object get() {
        Object d2Var = this.f13116d;
        if (d2Var == null) {
            synchronized (this) {
                d2Var = this.f13116d;
                if (d2Var == null) {
                    d2Var = new d2();
                    this.f13116d = d2Var;
                }
            }
        }
        return (d2) d2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e2.f13110a;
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
        return Objects.equals(obj, ReportTuringOwnerDataEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d2.class.getName());
    }
}
