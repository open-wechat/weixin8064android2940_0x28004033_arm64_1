package kq1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f293618d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f293618d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f293618d;
                if (qVar == null) {
                    qVar = new q();
                    this.f293618d = qVar;
                }
            }
        }
        return (q) qVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return r.f293615a;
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
        return "provider ".concat(q.class.getName());
    }
}
