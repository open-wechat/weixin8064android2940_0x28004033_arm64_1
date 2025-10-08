package hz0;

import com.tencent.mm.autogen.events.ReceiveAANewXmlEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f265795d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object d0Var = this.f265795d;
        if (d0Var == null) {
            synchronized (this) {
                d0Var = this.f265795d;
                if (d0Var == null) {
                    d0Var = new d0();
                    this.f265795d = d0Var;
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
        return Objects.equals(obj, ReceiveAANewXmlEvent.class);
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
