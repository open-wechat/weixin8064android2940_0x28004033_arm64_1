package fm1;

import com.tencent.mm.autogen.events.GiftCardEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f231764d = null;

    x0() {
    }

    @Override // zq.q
    public Object get() {
        Object w0Var = this.f231764d;
        if (w0Var == null) {
            synchronized (this) {
                w0Var = this.f231764d;
                if (w0Var == null) {
                    w0Var = new w0();
                    this.f231764d = w0Var;
                }
            }
        }
        return (w0) w0Var;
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
        return Objects.equals(obj, GiftCardEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w0.class.getName());
    }
}
