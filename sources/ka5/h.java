package ka5;

import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum h implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f288013d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f288013d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f288013d;
                if (eVar == null) {
                    eVar = new e();
                    this.f288013d = eVar;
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
                return f.f288009a;
            case "onProcess":
                return g.f288010a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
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
