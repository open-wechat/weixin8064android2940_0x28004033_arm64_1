package ac0;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2255d = null;

    v1() {
    }

    @Override // zq.q
    public Object get() {
        Object t1Var = this.f2255d;
        if (t1Var == null) {
            synchronized (this) {
                t1Var = this.f2255d;
                if (t1Var == null) {
                    t1Var = new t1();
                    this.f2255d = t1Var;
                }
            }
        }
        return (t1) t1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u1.f2252a;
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
        return Objects.equals(obj, CheckResUpdateCacheFileEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t1.class.getName());
    }
}
