package ee3;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum k implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f220759d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f220759d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f220759d;
                if (jVar == null) {
                    jVar = new j();
                    this.f220759d = jVar;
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
        return Objects.equals(obj, "pat");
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
