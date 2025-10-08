package q40;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum f1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f332958d = null;

    f1() {
    }

    @Override // zq.q
    public Object get() {
        Object e1Var = this.f332958d;
        if (e1Var == null) {
            synchronized (this) {
                e1Var = this.f332958d;
                if (e1Var == null) {
                    e1Var = new e1();
                    this.f332958d = e1Var;
                }
            }
        }
        return (e1) e1Var;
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
        return "provider ".concat(e1.class.getName());
    }
}
