package rz0;

import com.tencent.mm.autogen.events.FMsgGetNameEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f350887d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f350887d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f350887d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f350887d = a0Var;
                }
            }
        }
        return (a0) a0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b0.f350878a;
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
        return Objects.equals(obj, FMsgGetNameEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a0.class.getName());
    }
}
