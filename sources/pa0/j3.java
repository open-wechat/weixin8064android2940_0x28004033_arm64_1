package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum j3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f325991d = null;

    j3() {
    }

    @Override // zq.q
    public Object get() {
        Object i3Var = this.f325991d;
        if (i3Var == null) {
            synchronized (this) {
                i3Var = this.f325991d;
                if (i3Var == null) {
                    i3Var = new i3();
                    this.f325991d = i3Var;
                }
            }
        }
        return (i3) i3Var;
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
        return "provider ".concat(i3.class.getName());
    }
}
