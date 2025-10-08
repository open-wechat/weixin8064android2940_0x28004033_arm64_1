package xp4;

import java.util.Collections;

/* loaded from: classes.dex */
public enum g4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f425975d = null;

    g4() {
    }

    @Override // zq.q
    public Object get() {
        Object f4Var = this.f425975d;
        if (f4Var == null) {
            synchronized (this) {
                f4Var = this.f425975d;
                if (f4Var == null) {
                    f4Var = new f4();
                    this.f425975d = f4Var;
                }
            }
        }
        return (f4) f4Var;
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
        return "provider ".concat(f4.class.getName());
    }
}
