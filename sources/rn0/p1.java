package rn0;

import com.tencent.mm.autogen.events.AppMsgInsertEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum p1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f347402d = null;

    p1() {
    }

    @Override // zq.q
    public Object get() {
        Object n1Var = this.f347402d;
        if (n1Var == null) {
            synchronized (this) {
                n1Var = this.f347402d;
                if (n1Var == null) {
                    n1Var = new n1();
                    this.f347402d = n1Var;
                }
            }
        }
        return (n1) n1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return o1.f347392a;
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
        return Objects.equals(obj, AppMsgInsertEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n1.class.getName());
    }
}
