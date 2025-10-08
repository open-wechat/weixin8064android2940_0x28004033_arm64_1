package ho1;

import com.tencent.mm.autogen.events.DeleteMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f263704d = null;

    n2() {
    }

    @Override // zq.q
    public Object get() {
        Object l2Var = this.f263704d;
        if (l2Var == null) {
            synchronized (this) {
                l2Var = this.f263704d;
                if (l2Var == null) {
                    l2Var = new l2();
                    this.f263704d = l2Var;
                }
            }
        }
        return (l2) l2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return m2.f263700a;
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
        return Objects.equals(obj, DeleteMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l2.class.getName());
    }
}
