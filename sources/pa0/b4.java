package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum b4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f325926d = null;

    b4() {
    }

    @Override // zq.q
    public Object get() {
        Object a4Var = this.f325926d;
        if (a4Var == null) {
            synchronized (this) {
                a4Var = this.f325926d;
                if (a4Var == null) {
                    a4Var = new a4();
                    this.f325926d = a4Var;
                }
            }
        }
        return (a4) a4Var;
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
        return "provider ".concat(a4.class.getName());
    }
}
