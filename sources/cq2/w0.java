package cq2;

import com.tencent.mm.autogen.events.GetWcPaySignEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f205378d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object u0Var = this.f205378d;
        if (u0Var == null) {
            synchronized (this) {
                u0Var = this.f205378d;
                if (u0Var == null) {
                    u0Var = new u0();
                    this.f205378d = u0Var;
                }
            }
        }
        return (u0) u0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v0.f205374a;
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
        return Objects.equals(obj, GetWcPaySignEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u0.class.getName());
    }
}
