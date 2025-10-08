package id3;

import com.tencent.mm.autogen.events.SendMsgFailEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum h1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f269376d = null;

    h1() {
    }

    @Override // zq.q
    public Object get() {
        Object f1Var = this.f269376d;
        if (f1Var == null) {
            synchronized (this) {
                f1Var = this.f269376d;
                if (f1Var == null) {
                    f1Var = new f1();
                    this.f269376d = f1Var;
                }
            }
        }
        return (f1) f1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g1.f269370a;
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
        return Objects.equals(obj, SendMsgFailEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f1.class.getName());
    }
}
