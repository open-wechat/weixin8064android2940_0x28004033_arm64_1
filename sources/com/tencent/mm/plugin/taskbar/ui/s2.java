package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes5.dex */
public enum s2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f162804d = null;

    s2() {
    }

    @Override // zq.q
    public Object get() {
        Object q2Var = this.f162804d;
        if (q2Var == null) {
            synchronized (this) {
                q2Var = this.f162804d;
                if (q2Var == null) {
                    q2Var = new q2();
                    this.f162804d = q2Var;
                }
            }
        }
        return (q2) q2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r2.f162791a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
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
        return "provider ".concat(q2.class.getName());
    }
}
