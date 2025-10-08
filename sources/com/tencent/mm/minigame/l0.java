package com.tencent.mm.minigame;

/* loaded from: classes.dex */
public enum l0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f65048d = null;

    l0() {
    }

    @Override // zq.q
    public Object get() {
        Object k0Var = this.f65048d;
        if (k0Var == null) {
            synchronized (this) {
                k0Var = this.f65048d;
                if (k0Var == null) {
                    k0Var = new k0();
                    this.f65048d = k0Var;
                }
            }
        }
        return (k0) k0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        if (str.equals("creator")) {
            return Void.class;
        }
        return null;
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
