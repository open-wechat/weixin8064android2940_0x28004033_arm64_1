package o01;

import com.tencent.mm.autogen.events.RcptAddressEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f315846d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f315846d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f315846d;
                if (sVar == null) {
                    sVar = new s();
                    this.f315846d = sVar;
                }
            }
        }
        return (s) sVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t.f315843a;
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
        return Objects.equals(obj, RcptAddressEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s.class.getName());
    }
}
