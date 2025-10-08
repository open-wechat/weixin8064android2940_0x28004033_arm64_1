package pv1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f331111d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f331111d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f331111d;
                if (xVar == null) {
                    xVar = new x();
                    this.f331111d = xVar;
                }
            }
        }
        return (x) xVar;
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
        return Objects.equals(obj, 539) || Objects.equals(obj, 6693);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x.class.getName());
    }
}
