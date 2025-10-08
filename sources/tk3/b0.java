package tk3;

import com.tencent.mm.autogen.events.WalletQueryRemittanceStatusEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f365188d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f365188d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f365188d;
                if (zVar == null) {
                    zVar = new z();
                    this.f365188d = zVar;
                }
            }
        }
        return (z) zVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a0.f365184a;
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
        return Objects.equals(obj, WalletQueryRemittanceStatusEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z.class.getName());
    }
}
