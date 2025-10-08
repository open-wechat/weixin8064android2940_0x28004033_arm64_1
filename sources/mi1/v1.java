package mi1;

import com.tencent.mm.autogen.events.OnMoveTaskToBackEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305435d = null;

    v1() {
    }

    @Override // zq.q
    public Object get() {
        Object u1Var = this.f305435d;
        if (u1Var == null) {
            synchronized (this) {
                u1Var = this.f305435d;
                if (u1Var == null) {
                    u1Var = new u1();
                    this.f305435d = u1Var;
                }
            }
        }
        return (u1) u1Var;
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
        return Objects.equals(obj, OnMoveTaskToBackEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u1.class.getName());
    }
}
