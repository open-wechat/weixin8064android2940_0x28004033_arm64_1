package ac0;

import com.tencent.mm.autogen.events.JsapiResultEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum j1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2221d = null;

    j1() {
    }

    @Override // zq.q
    public Object get() {
        Object h1Var = this.f2221d;
        if (h1Var == null) {
            synchronized (this) {
                h1Var = this.f2221d;
                if (h1Var == null) {
                    h1Var = new h1();
                    this.f2221d = h1Var;
                }
            }
        }
        return (h1) h1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return i1.f2218a;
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
        return Objects.equals(obj, JsapiResultEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h1.class.getName());
    }
}
