package vt;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum q0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f385953d = null;

    q0() {
    }

    @Override // zq.q
    public Object get() {
        Object p0Var = this.f385953d;
        if (p0Var == null) {
            synchronized (this) {
                p0Var = this.f385953d;
                if (p0Var == null) {
                    p0Var = new p0();
                    this.f385953d = p0Var;
                }
            }
        }
        return (p0) p0Var;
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
        return "provider ".concat(p0.class.getName());
    }
}
