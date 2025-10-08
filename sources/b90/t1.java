package b90;

import com.tencent.mm.autogen.events.ReportCCDataByFinderEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f13157d = null;

    t1() {
    }

    @Override // zq.q
    public Object get() {
        Object r1Var = this.f13157d;
        if (r1Var == null) {
            synchronized (this) {
                r1Var = this.f13157d;
                if (r1Var == null) {
                    r1Var = new r1();
                    this.f13157d = r1Var;
                }
            }
        }
        return (r1) r1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s1.f13151a;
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
        return Objects.equals(obj, ReportCCDataByFinderEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r1.class.getName());
    }
}
