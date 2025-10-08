package rk3;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f346786d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f346786d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f346786d;
                if (pVar == null) {
                    pVar = new p();
                    this.f346786d = pVar;
                }
            }
        }
        return (p) pVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return q.f346783a;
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
        return "provider ".concat(p.class.getName());
    }
}
