package ut;

import com.tencent.mm.autogen.events.MsgSynchronizeABTestEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375531d = null;

    s2() {
    }

    @Override // zq.q
    public Object get() {
        Object q2Var = this.f375531d;
        if (q2Var == null) {
            synchronized (this) {
                q2Var = this.f375531d;
                if (q2Var == null) {
                    q2Var = new q2();
                    this.f375531d = q2Var;
                }
            }
        }
        return (q2) q2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r2.f375524a;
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
        return Objects.equals(obj, MsgSynchronizeABTestEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q2.class.getName());
    }
}
