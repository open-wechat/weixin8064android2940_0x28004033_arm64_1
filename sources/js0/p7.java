package js0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum p7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f283684d = null;

    p7() {
    }

    @Override // zq.q
    public Object get() {
        Object o7Var = this.f283684d;
        if (o7Var == null) {
            synchronized (this) {
                o7Var = this.f283684d;
                if (o7Var == null) {
                    o7Var = new o7();
                    this.f283684d = o7Var;
                }
            }
        }
        return (o7) o7Var;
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
        return "provider ".concat(o7.class.getName());
    }
}
