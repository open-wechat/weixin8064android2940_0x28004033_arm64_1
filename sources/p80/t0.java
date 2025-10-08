package p80;

import java.util.Collections;

/* loaded from: classes.dex */
public enum t0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f325736d = null;

    t0() {
    }

    @Override // zq.q
    public Object get() {
        Object s0Var = this.f325736d;
        if (s0Var == null) {
            synchronized (this) {
                s0Var = this.f325736d;
                if (s0Var == null) {
                    s0Var = new s0();
                    this.f325736d = s0Var;
                }
            }
        }
        return (s0) s0Var;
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
        return "provider ".concat(s0.class.getName());
    }
}
