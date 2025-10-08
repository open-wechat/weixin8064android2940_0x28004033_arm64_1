package qv1;

import com.tencent.mm.autogen.events.AppActiveEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f340432d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f340432d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f340432d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f340432d = a0Var;
                }
            }
        }
        return (a0) a0Var;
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
        return Objects.equals(obj, AppActiveEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a0.class.getName());
    }
}
