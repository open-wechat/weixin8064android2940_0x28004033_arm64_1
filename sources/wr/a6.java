package wr;

import com.tencent.mm.autogen.events.TraceOperationEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416536d = null;

    a6() {
    }

    @Override // zq.q
    public Object get() {
        Object y5Var = this.f416536d;
        if (y5Var == null) {
            synchronized (this) {
                y5Var = this.f416536d;
                if (y5Var == null) {
                    y5Var = new y5();
                    this.f416536d = y5Var;
                }
            }
        }
        return (y5) y5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z5.f416714a;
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
        return Objects.equals(obj, TraceOperationEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y5.class.getName());
    }
}
