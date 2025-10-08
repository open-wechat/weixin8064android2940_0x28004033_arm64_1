package b90;

import com.tencent.mm.autogen.events.KindaNotifyEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum k1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f13130d = null;

    k1() {
    }

    @Override // zq.q
    public Object get() {
        Object i1Var = this.f13130d;
        if (i1Var == null) {
            synchronized (this) {
                i1Var = this.f13130d;
                if (i1Var == null) {
                    i1Var = new i1();
                    this.f13130d = i1Var;
                }
            }
        }
        return (i1) i1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return j1.f13127a;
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
        return Objects.equals(obj, KindaNotifyEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i1.class.getName());
    }
}
