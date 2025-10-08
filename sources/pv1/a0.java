package pv1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f331095d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f331095d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f331095d;
                if (zVar == null) {
                    zVar = new z();
                    this.f331095d = zVar;
                }
            }
        }
        return (z) zVar;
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
        return Objects.equals(obj, "ilink_device_update");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z.class.getName());
    }
}
