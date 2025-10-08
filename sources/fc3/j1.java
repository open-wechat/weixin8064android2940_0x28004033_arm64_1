package fc3;

import com.tencent.mm.autogen.events.OnSwitchTopStoryTabEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum j1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f227742d = null;

    j1() {
    }

    @Override // zq.q
    public Object get() {
        Object h1Var = this.f227742d;
        if (h1Var == null) {
            synchronized (this) {
                h1Var = this.f227742d;
                if (h1Var == null) {
                    h1Var = new h1();
                    this.f227742d = h1Var;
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
                return i1.f227736a;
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
        return Objects.equals(obj, OnSwitchTopStoryTabEvent.class);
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
