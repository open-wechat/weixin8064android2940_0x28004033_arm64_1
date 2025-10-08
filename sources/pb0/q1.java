package pb0;

import com.tencent.mm.autogen.events.RequestEnterWalletEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum q1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326315d = null;

    q1() {
    }

    @Override // zq.q
    public Object get() {
        Object p1Var = this.f326315d;
        if (p1Var == null) {
            synchronized (this) {
                p1Var = this.f326315d;
                if (p1Var == null) {
                    p1Var = new p1();
                    this.f326315d = p1Var;
                }
            }
        }
        return (p1) p1Var;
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
        return Objects.equals(obj, RequestEnterWalletEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p1.class.getName());
    }
}
