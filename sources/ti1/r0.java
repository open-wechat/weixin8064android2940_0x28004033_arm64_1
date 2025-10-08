package ti1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f364735d = null;

    r0() {
    }

    @Override // zq.q
    public Object get() {
        Object q0Var = this.f364735d;
        if (q0Var == null) {
            synchronized (this) {
                q0Var = this.f364735d;
                if (q0Var == null) {
                    q0Var = new q0();
                    this.f364735d = q0Var;
                }
            }
        }
        return (q0) q0Var;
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
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q0.class.getName());
    }
}
