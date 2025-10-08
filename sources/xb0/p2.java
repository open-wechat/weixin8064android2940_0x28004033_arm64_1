package xb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum p2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422115d = null;

    p2() {
    }

    @Override // zq.q
    public Object get() {
        Object o2Var = this.f422115d;
        if (o2Var == null) {
            synchronized (this) {
                o2Var = this.f422115d;
                if (o2Var == null) {
                    o2Var = new o2();
                    this.f422115d = o2Var;
                }
            }
        }
        return (o2) o2Var;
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
        return "provider ".concat(o2.class.getName());
    }
}
