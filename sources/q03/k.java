package q03;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum k implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f332066d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f332066d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f332066d;
                if (jVar == null) {
                    jVar = new j();
                    this.f332066d = jVar;
                }
            }
        }
        return (j) jVar;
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
        return Objects.equals(obj, 54) || Objects.equals(obj, 55);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j.class.getName());
    }
}
