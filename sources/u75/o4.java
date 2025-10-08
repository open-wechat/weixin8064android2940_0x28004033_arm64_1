package u75;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f371088d = null;

    o4() {
    }

    @Override // zq.q
    public Object get() {
        Object n4Var = this.f371088d;
        if (n4Var == null) {
            synchronized (this) {
                n4Var = this.f371088d;
                if (n4Var == null) {
                    n4Var = new n4();
                    this.f371088d = n4Var;
                }
            }
        }
        return (n4) n4Var;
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
        return "provider ".concat(n4.class.getName());
    }
}
