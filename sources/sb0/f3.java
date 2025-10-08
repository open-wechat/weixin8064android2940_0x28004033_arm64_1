package sb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum f3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f354308d = null;

    f3() {
    }

    @Override // zq.q
    public Object get() {
        Object e3Var = this.f354308d;
        if (e3Var == null) {
            synchronized (this) {
                e3Var = this.f354308d;
                if (e3Var == null) {
                    e3Var = new e3();
                    this.f354308d = e3Var;
                }
            }
        }
        return (e3) e3Var;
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
        return "provider ".concat(e3.class.getName());
    }
}
