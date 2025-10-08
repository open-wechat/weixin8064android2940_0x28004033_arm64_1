package vt;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l0 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f385942d = null;

    l0() {
    }

    @Override // zq.q
    public Object get() {
        Object k0Var = this.f385942d;
        if (k0Var == null) {
            synchronized (this) {
                k0Var = this.f385942d;
                if (k0Var == null) {
                    k0Var = new k0();
                    this.f385942d = k0Var;
                }
            }
        }
        return (k0) k0Var;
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
        return "provider ".concat(k0.class.getName());
    }
}
