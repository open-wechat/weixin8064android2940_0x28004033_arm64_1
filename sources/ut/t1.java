package ut;

import com.tencent.mm.autogen.events.BackupCoreResetEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375534d = null;

    t1() {
    }

    @Override // zq.q
    public Object get() {
        Object r1Var = this.f375534d;
        if (r1Var == null) {
            synchronized (this) {
                r1Var = this.f375534d;
                if (r1Var == null) {
                    r1Var = new r1();
                    this.f375534d = r1Var;
                }
            }
        }
        return (r1) r1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s1.f375528a;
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
        return Objects.equals(obj, BackupCoreResetEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r1.class.getName());
    }
}
