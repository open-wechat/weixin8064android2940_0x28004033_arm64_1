package o01;

import com.tencent.mm.autogen.events.RcptRecentAddrEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f315851d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f315851d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f315851d;
                if (vVar == null) {
                    vVar = new v();
                    this.f315851d = vVar;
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
                return w.f315848a;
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
        return Objects.equals(obj, RcptRecentAddrEvent.class);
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
