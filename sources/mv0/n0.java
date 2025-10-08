package mv0;

import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum n0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f307271d = null;

    n0() {
    }

    @Override // zq.q
    public Object get() {
        Object m0Var = this.f307271d;
        if (m0Var == null) {
            synchronized (this) {
                m0Var = this.f307271d;
                if (m0Var == null) {
                    m0Var = new m0();
                    this.f307271d = m0Var;
                }
            }
        }
        return (m0) m0Var;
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
        return Objects.equals(obj, PostSyncTaskEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m0.class.getName());
    }
}
