package jr;

import com.tencent.mm.autogen.events.NewNotificationEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f282346d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f282346d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f282346d;
                if (yVar == null) {
                    yVar = new y();
                    this.f282346d = yVar;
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
                return z.f282412a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, NewNotificationEvent.class);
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
