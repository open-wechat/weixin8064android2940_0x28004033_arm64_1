package m62;

import com.tencent.mm.autogen.events.FinderLiveTipsBarEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f302868d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f302868d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f302868d;
                if (uVar == null) {
                    uVar = new u();
                    this.f302868d = uVar;
                }
            }
        }
        return (u) uVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e0.f302864a;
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
        return Objects.equals(obj, FinderLiveTipsBarEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u.class.getName());
    }
}
