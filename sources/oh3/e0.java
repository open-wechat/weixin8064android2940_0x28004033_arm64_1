package oh3;

import com.tencent.mm.autogen.events.QueryRecordMsgMediaListEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f319654d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object d0Var = this.f319654d;
        if (d0Var == null) {
            synchronized (this) {
                d0Var = this.f319654d;
                if (d0Var == null) {
                    d0Var = new d0();
                    this.f319654d = d0Var;
                }
            }
        }
        return (d0) d0Var;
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
        return Objects.equals(obj, QueryRecordMsgMediaListEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d0.class.getName());
    }
}
