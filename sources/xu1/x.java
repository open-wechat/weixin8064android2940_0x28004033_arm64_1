package xu1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f427671d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f427671d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f427671d;
                if (vVar == null) {
                    vVar = new v();
                    this.f427671d = vVar;
                }
            }
        }
        return (v) vVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return w.f427668a;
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
        return "provider ".concat(v.class.getName());
    }
}
