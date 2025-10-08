package ac0;

import com.tencent.mm.autogen.events.WebViewShortcutCommandEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum m1 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f2231d = null;

    m1() {
    }

    @Override // zq.q
    public Object get() {
        Object k1Var = this.f2231d;
        if (k1Var == null) {
            synchronized (this) {
                k1Var = this.f2231d;
                if (k1Var == null) {
                    k1Var = new k1();
                    this.f2231d = k1Var;
                }
            }
        }
        return (k1) k1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l1.f2225a;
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
        return Objects.equals(obj, WebViewShortcutCommandEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k1.class.getName());
    }
}
