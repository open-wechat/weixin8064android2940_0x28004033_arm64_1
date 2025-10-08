package uz2;

import com.tencent.mm.autogen.events.StartActivityEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f377110d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object x0Var = this.f377110d;
        if (x0Var == null) {
            synchronized (this) {
                x0Var = this.f377110d;
                if (x0Var == null) {
                    x0Var = new x0();
                    this.f377110d = x0Var;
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
                return Collections.EMPTY_LIST;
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
        return Objects.equals(obj, StartActivityEvent.class);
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
