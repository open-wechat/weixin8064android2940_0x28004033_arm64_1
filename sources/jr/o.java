package jr;

import com.tencent.mm.autogen.events.SessionChangeEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f282388d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f282388d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f282388d;
                if (mVar == null) {
                    mVar = new m();
                    this.f282388d = mVar;
                }
            }
        }
        return (m) mVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n.f282382a;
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
        return Objects.equals(obj, SessionChangeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m.class.getName());
    }
}
