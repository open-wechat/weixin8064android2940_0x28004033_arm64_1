package ut;

import com.tencent.mm.autogen.events.MsgSynchronizeStartEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375454d = null;

    a3() {
    }

    @Override // zq.q
    public Object get() {
        Object y2Var = this.f375454d;
        if (y2Var == null) {
            synchronized (this) {
                y2Var = this.f375454d;
                if (y2Var == null) {
                    y2Var = new y2();
                    this.f375454d = y2Var;
                }
            }
        }
        return (y2) y2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z2.f375561a;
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
        return Objects.equals(obj, MsgSynchronizeStartEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y2.class.getName());
    }
}
