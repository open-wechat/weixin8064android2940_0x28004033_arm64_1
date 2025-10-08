package fc3;

import com.tencent.mm.autogen.events.OnEnterTopStoryTabEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f227784d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object s0Var = this.f227784d;
        if (s0Var == null) {
            synchronized (this) {
                s0Var = this.f227784d;
                if (s0Var == null) {
                    s0Var = new s0();
                    this.f227784d = s0Var;
                }
            }
        }
        return (s0) s0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t0.f227781a;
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
        return Objects.equals(obj, OnEnterTopStoryTabEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s0.class.getName());
    }
}
