package so;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f357646d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f357646d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f357646d;
                if (bVar == null) {
                    bVar = new b();
                    this.f357646d = bVar;
                }
            }
        }
        return (b) bVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h.f357643a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b.class.getName());
    }
}
