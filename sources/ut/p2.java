package ut;

import com.tencent.mm.autogen.events.BackupUSBStopActionEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum p2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375517d = null;

    p2() {
    }

    @Override // zq.q
    public Object get() {
        Object n2Var = this.f375517d;
        if (n2Var == null) {
            synchronized (this) {
                n2Var = this.f375517d;
                if (n2Var == null) {
                    n2Var = new n2();
                    this.f375517d = n2Var;
                }
            }
        }
        return (n2) n2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return o2.f375513a;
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
        return Objects.equals(obj, BackupUSBStopActionEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n2.class.getName());
    }
}
