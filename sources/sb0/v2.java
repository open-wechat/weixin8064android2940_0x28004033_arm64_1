package sb0;

import com.tencent.mm.autogen.events.BypCommonBizWebSearchRedDotEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f354388d = null;

    v2() {
    }

    @Override // zq.q
    public Object get() {
        Object u2Var = this.f354388d;
        if (u2Var == null) {
            synchronized (this) {
                u2Var = this.f354388d;
                if (u2Var == null) {
                    u2Var = new u2();
                    this.f354388d = u2Var;
                }
            }
        }
        return (u2) u2Var;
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
        return Objects.equals(obj, BypCommonBizWebSearchRedDotEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u2.class.getName());
    }
}
