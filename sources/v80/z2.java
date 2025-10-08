package v80;

import java.util.Collections;

/* loaded from: classes.dex */
public enum z2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f380201d = null;

    z2() {
    }

    @Override // zq.q
    public Object get() {
        Object y2Var = this.f380201d;
        if (y2Var == null) {
            synchronized (this) {
                y2Var = this.f380201d;
                if (y2Var == null) {
                    y2Var = new y2();
                    this.f380201d = y2Var;
                }
            }
        }
        return (y2) y2Var;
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
        return "provider ".concat(y2.class.getName());
    }
}
