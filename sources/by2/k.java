package by2;

import java.util.Collections;
import zq.q;

/* loaded from: classes4.dex */
public enum k implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f18650d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f18650d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f18650d;
                if (jVar == null) {
                    jVar = new j();
                    this.f18650d = jVar;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j.class.getName());
    }
}
