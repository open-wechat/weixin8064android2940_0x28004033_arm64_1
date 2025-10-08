package id3;

import com.tencent.mm.autogen.events.OmitAllFailSnsMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f269419d = null;

    z0() {
    }

    @Override // zq.q
    public Object get() {
        Object x0Var = this.f269419d;
        if (x0Var == null) {
            synchronized (this) {
                x0Var = this.f269419d;
                if (x0Var == null) {
                    x0Var = new x0();
                    this.f269419d = x0Var;
                }
            }
        }
        return (x0) x0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y0.f269414a;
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
        return Objects.equals(obj, OmitAllFailSnsMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x0.class.getName());
    }
}
