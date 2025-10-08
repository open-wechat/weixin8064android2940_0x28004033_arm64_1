package fq3;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f232856d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f232856d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f232856d;
                if (yVar == null) {
                    yVar = new y();
                    this.f232856d = yVar;
                }
            }
        }
        return (y) yVar;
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
        return Objects.equals(obj, "ShakeCardRedDot");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y.class.getName());
    }
}
