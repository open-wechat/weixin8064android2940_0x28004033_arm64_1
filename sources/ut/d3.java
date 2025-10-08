package ut;

import com.tencent.mm.autogen.events.PomGetA8keyRedirectEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375472d = null;

    d3() {
    }

    @Override // zq.q
    public Object get() {
        Object b3Var = this.f375472d;
        if (b3Var == null) {
            synchronized (this) {
                b3Var = this.f375472d;
                if (b3Var == null) {
                    b3Var = new b3();
                    this.f375472d = b3Var;
                }
            }
        }
        return (b3) b3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c3.f375469a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, PomGetA8keyRedirectEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b3.class.getName());
    }
}
