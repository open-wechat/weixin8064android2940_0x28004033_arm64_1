package ut;

import com.tencent.mm.autogen.events.BackupStartMergeEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum m2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375505d = null;

    m2() {
    }

    @Override // zq.q
    public Object get() {
        Object k2Var = this.f375505d;
        if (k2Var == null) {
            synchronized (this) {
                k2Var = this.f375505d;
                if (k2Var == null) {
                    k2Var = new k2();
                    this.f375505d = k2Var;
                }
            }
        }
        return (k2) k2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l2.f375498a;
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
        return Objects.equals(obj, BackupStartMergeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k2.class.getName());
    }
}
