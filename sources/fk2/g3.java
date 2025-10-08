package fk2;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum g3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f230340d = null;

    g3() {
    }

    @Override // zq.q
    public Object get() {
        Object f3Var = this.f230340d;
        if (f3Var == null) {
            synchronized (this) {
                f3Var = this.f230340d;
                if (f3Var == null) {
                    f3Var = new f3();
                    this.f230340d = f3Var;
                }
            }
        }
        return (f3) f3Var;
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
        return "provider ".concat(f3.class.getName());
    }
}
