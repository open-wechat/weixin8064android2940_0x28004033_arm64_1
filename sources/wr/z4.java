package wr;

import com.tencent.mm.autogen.events.SDKOpenBusiLuckyMoneyEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416713d = null;

    z4() {
    }

    @Override // zq.q
    public Object get() {
        Object x4Var = this.f416713d;
        if (x4Var == null) {
            synchronized (this) {
                x4Var = this.f416713d;
                if (x4Var == null) {
                    x4Var = new x4();
                    this.f416713d = x4Var;
                }
            }
        }
        return (x4) x4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y4.f416704a;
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
        return Objects.equals(obj, SDKOpenBusiLuckyMoneyEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x4.class.getName());
    }
}
