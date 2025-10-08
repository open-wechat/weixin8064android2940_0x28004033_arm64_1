package fc3;

import com.tencent.mm.autogen.events.ForwardChattingReportEndEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f227791d = null;

    x0() {
    }

    @Override // zq.q
    public Object get() {
        Object v0Var = this.f227791d;
        if (v0Var == null) {
            synchronized (this) {
                v0Var = this.f227791d;
                if (v0Var == null) {
                    v0Var = new v0();
                    this.f227791d = v0Var;
                }
            }
        }
        return (v0) v0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return w0.f227786a;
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
        return Objects.equals(obj, ForwardChattingReportEndEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v0.class.getName());
    }
}
