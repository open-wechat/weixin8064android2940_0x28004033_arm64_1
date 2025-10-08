package wt1;

import com.tencent.mm.autogen.events.ManualAuthEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417147d = null;

    v2() {
    }

    @Override // zq.q
    public Object get() {
        Object t2Var = this.f417147d;
        if (t2Var == null) {
            synchronized (this) {
                t2Var = this.f417147d;
                if (t2Var == null) {
                    t2Var = new t2();
                    this.f417147d = t2Var;
                }
            }
        }
        return (t2) t2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u2.f417141a;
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
        return Objects.equals(obj, ManualAuthEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t2.class.getName());
    }
}
