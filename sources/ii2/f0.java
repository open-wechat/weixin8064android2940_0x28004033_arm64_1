package ii2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f270273d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f270273d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f270273d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f270273d = e0Var;
                }
            }
        }
        return (e0) e0Var;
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
        return Objects.equals(obj, "FinderHotWordsJumpMsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e0.class.getName());
    }
}
