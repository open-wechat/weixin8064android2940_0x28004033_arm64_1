package ea1;

import com.tencent.mm.autogen.events.DyeingTemplateMsgReceiveEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f219984d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f219984d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f219984d;
                if (oVar == null) {
                    oVar = new o();
                    this.f219984d = oVar;
                }
            }
        }
        return (o) oVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return p.f219981a;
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
        return Objects.equals(obj, DyeingTemplateMsgReceiveEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o.class.getName());
    }
}
