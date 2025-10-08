package jr;

import com.tencent.mm.autogen.events.GpsInfoEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f282409d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f282409d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f282409d;
                if (vVar == null) {
                    vVar = new v();
                    this.f282409d = vVar;
                }
            }
        }
        return (v) vVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return w.f282406a;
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
        return Objects.equals(obj, GpsInfoEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v.class.getName());
    }
}
