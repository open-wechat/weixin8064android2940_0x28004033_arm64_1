package nd2;

import java.util.Collections;

/* loaded from: classes.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f310239d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object t0Var = this.f310239d;
        if (t0Var == null) {
            synchronized (this) {
                t0Var = this.f310239d;
                if (t0Var == null) {
                    t0Var = new t0();
                    this.f310239d = t0Var;
                }
            }
        }
        return (t0) t0Var;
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
        return "provider ".concat(t0.class.getName());
    }
}
