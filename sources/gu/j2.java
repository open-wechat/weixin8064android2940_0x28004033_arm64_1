package gu;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum j2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f255952d = null;

    j2() {
    }

    @Override // zq.q
    public Object get() {
        Object g2Var = this.f255952d;
        if (g2Var == null) {
            synchronized (this) {
                g2Var = this.f255952d;
                if (g2Var == null) {
                    g2Var = new g2();
                    this.f255952d = g2Var;
                }
            }
        }
        return (g2) g2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return h2.f255939a;
            case "onProcess":
                return i2.f255945a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g2.class.getName());
    }
}
