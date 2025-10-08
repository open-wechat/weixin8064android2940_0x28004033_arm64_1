package gz1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f257140d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f257140d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f257140d;
                if (uVar == null) {
                    uVar = new u();
                    this.f257140d = uVar;
                }
            }
        }
        return (u) uVar;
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
        return Objects.equals(obj, 3565) || Objects.equals(obj, 3512) || Objects.equals(obj, 3870);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u.class.getName());
    }
}
