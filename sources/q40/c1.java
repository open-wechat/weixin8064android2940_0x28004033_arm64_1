package q40;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum c1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f332940d = null;

    c1() {
    }

    @Override // zq.q
    public Object get() {
        Object b1Var = this.f332940d;
        if (b1Var == null) {
            synchronized (this) {
                b1Var = this.f332940d;
                if (b1Var == null) {
                    b1Var = new b1();
                    this.f332940d = b1Var;
                }
            }
        }
        return (b1) b1Var;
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
        return "provider ".concat(b1.class.getName());
    }
}
