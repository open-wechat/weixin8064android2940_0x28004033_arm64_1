package aw0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum i2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f9781d = null;

    i2() {
    }

    @Override // zq.q
    public Object get() {
        Object g2Var = this.f9781d;
        if (g2Var == null) {
            synchronized (this) {
                g2Var = this.f9781d;
                if (g2Var == null) {
                    g2Var = new g2();
                    this.f9781d = g2Var;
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
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h2.f9766a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(g2.class.getName());
    }
}
