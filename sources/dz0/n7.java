package dz0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum n7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217293d = null;

    n7() {
    }

    @Override // zq.q
    public Object get() {
        Object m7Var = this.f217293d;
        if (m7Var == null) {
            synchronized (this) {
                m7Var = this.f217293d;
                if (m7Var == null) {
                    m7Var = new m7();
                    this.f217293d = m7Var;
                }
            }
        }
        return (m7) m7Var;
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
        return "provider ".concat(m7.class.getName());
    }
}
