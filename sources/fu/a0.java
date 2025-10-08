package fu;

import com.tencent.mm.autogen.events.CheckHotPatchAlertEvent;
import com.tencent.mm.autogen.events.CheckTinkerUpdateEvent;
import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f233598d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f233598d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f233598d;
                if (yVar == null) {
                    yVar = new y();
                    this.f233598d = yVar;
                }
            }
        }
        return (y) yVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z.f233621a;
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
        return Objects.equals(obj, CheckHotPatchAlertEvent.class) || Objects.equals(obj, DynamicConfigUpdatedEvent.class) || Objects.equals(obj, CheckTinkerUpdateEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y.class.getName());
    }
}
