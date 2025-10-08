package pb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum u3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326336d = null;

    u3() {
    }

    @Override // zq.q
    public Object get() {
        Object s3Var = this.f326336d;
        if (s3Var == null) {
            synchronized (this) {
                s3Var = this.f326336d;
                if (s3Var == null) {
                    s3Var = new s3();
                    this.f326336d = s3Var;
                }
            }
        }
        return (s3) s3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return t3.f326330a;
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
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
        return "provider ".concat(s3.class.getName());
    }
}
