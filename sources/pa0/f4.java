package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f325961d = null;

    f4() {
    }

    @Override // zq.q
    public Object get() {
        Object e4Var = this.f325961d;
        if (e4Var == null) {
            synchronized (this) {
                e4Var = this.f325961d;
                if (e4Var == null) {
                    e4Var = new e4();
                    this.f325961d = e4Var;
                }
            }
        }
        return (e4) e4Var;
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
        return "provider ".concat(e4.class.getName());
    }
}
