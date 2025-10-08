package wb3;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f390375d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f390375d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f390375d;
                if (vVar == null) {
                    vVar = new v();
                    this.f390375d = vVar;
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
                return w.f390371a;
            case "onProcess":
                return x.f390372a;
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
