package ib1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum z0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f269157d = null;

    z0() {
    }

    @Override // zq.q
    public Object get() {
        Object y0Var = this.f269157d;
        if (y0Var == null) {
            synchronized (this) {
                y0Var = this.f269157d;
                if (y0Var == null) {
                    y0Var = new y0();
                    this.f269157d = y0Var;
                }
            }
        }
        return (y0) y0Var;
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
        return "provider ".concat(y0.class.getName());
    }
}
