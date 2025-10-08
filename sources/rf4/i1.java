package rf4;

import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f345044d = null;

    i1() {
    }

    @Override // zq.q
    public Object get() {
        Object g1Var = this.f345044d;
        if (g1Var == null) {
            synchronized (this) {
                g1Var = this.f345044d;
                if (g1Var == null) {
                    g1Var = new g1();
                    this.f345044d = g1Var;
                }
            }
        }
        return (g1) g1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h1.f345040a;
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
        return Objects.equals(obj, WalletGetUserInfoEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g1.class.getName());
    }
}
