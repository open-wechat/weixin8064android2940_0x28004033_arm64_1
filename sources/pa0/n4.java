package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum n4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326040d = null;

    n4() {
    }

    @Override // zq.q
    public Object get() {
        Object m4Var = this.f326040d;
        if (m4Var == null) {
            synchronized (this) {
                m4Var = this.f326040d;
                if (m4Var == null) {
                    m4Var = new m4();
                    this.f326040d = m4Var;
                }
            }
        }
        return (m4) m4Var;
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
        return "provider ".concat(m4.class.getName());
    }
}
