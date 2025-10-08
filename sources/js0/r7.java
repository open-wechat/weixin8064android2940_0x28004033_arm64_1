package js0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum r7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f283710d = null;

    r7() {
    }

    @Override // zq.q
    public Object get() {
        Object q7Var = this.f283710d;
        if (q7Var == null) {
            synchronized (this) {
                q7Var = this.f283710d;
                if (q7Var == null) {
                    q7Var = new q7();
                    this.f283710d = q7Var;
                }
            }
        }
        return (q7) q7Var;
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
        return "provider ".concat(q7.class.getName());
    }
}
