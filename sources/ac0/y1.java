package ac0;

import com.tencent.mm.autogen.events.WebviewReportPublisherIdEvent;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum y1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2265d = null;

    y1() {
    }

    @Override // zq.q
    public Object get() {
        Object w1Var = this.f2265d;
        if (w1Var == null) {
            synchronized (this) {
                w1Var = this.f2265d;
                if (w1Var == null) {
                    w1Var = new w1();
                    this.f2265d = w1Var;
                }
            }
        }
        return (w1) w1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x1.f2259a;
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
        return Objects.equals(obj, WebviewReportPublisherIdEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w1.class.getName());
    }
}
