package ut;

import com.tencent.mm.autogen.events.BackupGetA8keyRedirectEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375549d = null;

    w1() {
    }

    @Override // zq.q
    public Object get() {
        Object u1Var = this.f375549d;
        if (u1Var == null) {
            synchronized (this) {
                u1Var = this.f375549d;
                if (u1Var == null) {
                    u1Var = new u1();
                    this.f375549d = u1Var;
                }
            }
        }
        return (u1) u1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v1.f375542a;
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
        return Objects.equals(obj, BackupGetA8keyRedirectEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u1.class.getName());
    }
}
