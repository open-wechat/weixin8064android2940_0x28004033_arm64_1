package gx;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum b2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256679d = null;

    b2() {
    }

    @Override // zq.q
    public Object get() {
        Object a2Var = this.f256679d;
        if (a2Var == null) {
            synchronized (this) {
                a2Var = this.f256679d;
                if (a2Var == null) {
                    a2Var = new a2();
                    this.f256679d = a2Var;
                }
            }
        }
        return (a2) a2Var;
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
        return "provider ".concat(a2.class.getName());
    }
}
