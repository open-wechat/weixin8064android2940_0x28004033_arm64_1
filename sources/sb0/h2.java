package sb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum h2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f354318d = null;

    h2() {
    }

    @Override // zq.q
    public Object get() {
        Object g2Var = this.f354318d;
        if (g2Var == null) {
            synchronized (this) {
                g2Var = this.f354318d;
                if (g2Var == null) {
                    g2Var = new g2();
                    this.f354318d = g2Var;
                }
            }
        }
        return (g2) g2Var;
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
        return "provider ".concat(g2.class.getName());
    }
}
