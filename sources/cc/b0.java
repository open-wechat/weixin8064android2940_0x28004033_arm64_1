package cc;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f22011d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f22011d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f22011d;
                if (yVar == null) {
                    yVar = new y();
                    this.f22011d = yVar;
                }
            }
        }
        return (y) yVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return z.f22033a;
            case "onProcess":
                return a0.f22007a;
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
        return "provider ".concat(y.class.getName());
    }
}
