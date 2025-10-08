package ac0;

import com.tencent.mm.autogen.events.WebviewReportTmplTransferEvent;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum b2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2193d = null;

    b2() {
    }

    @Override // zq.q
    public Object get() {
        Object z1Var = this.f2193d;
        if (z1Var == null) {
            synchronized (this) {
                z1Var = this.f2193d;
                if (z1Var == null) {
                    z1Var = new z1();
                    this.f2193d = z1Var;
                }
            }
        }
        return (z1) z1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a2.f2186a;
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
        return Objects.equals(obj, WebviewReportTmplTransferEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z1.class.getName());
    }
}
