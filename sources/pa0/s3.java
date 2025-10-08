package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum s3 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f326072d = null;

    s3() {
    }

    @Override // zq.q
    public Object get() {
        Object r3Var = this.f326072d;
        if (r3Var == null) {
            synchronized (this) {
                r3Var = this.f326072d;
                if (r3Var == null) {
                    r3Var = new r3();
                    this.f326072d = r3Var;
                }
            }
        }
        return (r3) r3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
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
        return "provider ".concat(r3.class.getName());
    }
}
