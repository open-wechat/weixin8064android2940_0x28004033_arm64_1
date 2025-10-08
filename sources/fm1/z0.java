package fm1;

import com.tencent.mm.autogen.events.ShareCouponCardEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f231772d = null;

    z0() {
    }

    @Override // zq.q
    public Object get() {
        Object y0Var = this.f231772d;
        if (y0Var == null) {
            synchronized (this) {
                y0Var = this.f231772d;
                if (y0Var == null) {
                    y0Var = new y0();
                    this.f231772d = y0Var;
                }
            }
        }
        return (y0) y0Var;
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
        return Objects.equals(obj, ShareCouponCardEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y0.class.getName());
    }
}
