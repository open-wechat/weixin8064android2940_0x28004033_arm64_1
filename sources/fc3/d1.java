package fc3;

import com.tencent.mm.autogen.events.OnTopStoryAppOutEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f227725d = null;

    d1() {
    }

    @Override // zq.q
    public Object get() {
        Object b1Var = this.f227725d;
        if (b1Var == null) {
            synchronized (this) {
                b1Var = this.f227725d;
                if (b1Var == null) {
                    b1Var = new b1();
                    this.f227725d = b1Var;
                }
            }
        }
        return (b1) b1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c1.f227719a;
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
        return Objects.equals(obj, OnTopStoryAppOutEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b1.class.getName());
    }
}
