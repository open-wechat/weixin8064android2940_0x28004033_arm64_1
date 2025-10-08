package ur2;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375253d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f375253d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f375253d;
                if (eVar == null) {
                    eVar = new e();
                    this.f375253d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return f.f375250a;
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
        return "provider ".concat(e.class.getName());
    }
}
