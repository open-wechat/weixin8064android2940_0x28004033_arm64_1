package js0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum h8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f283534d = null;

    h8() {
    }

    @Override // zq.q
    public Object get() {
        Object g8Var = this.f283534d;
        if (g8Var == null) {
            synchronized (this) {
                g8Var = this.f283534d;
                if (g8Var == null) {
                    g8Var = new g8();
                    this.f283534d = g8Var;
                }
            }
        }
        return (g8) g8Var;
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
        return "provider ".concat(g8.class.getName());
    }
}
