package dz0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum b7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217080d = null;

    b7() {
    }

    @Override // zq.q
    public Object get() {
        Object a7Var = this.f217080d;
        if (a7Var == null) {
            synchronized (this) {
                a7Var = this.f217080d;
                if (a7Var == null) {
                    a7Var = new a7();
                    this.f217080d = a7Var;
                }
            }
        }
        return (a7) a7Var;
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
        return "provider ".concat(a7.class.getName());
    }
}
