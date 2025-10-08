package fl0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f231023d = null;

    a7() {
    }

    @Override // zq.q
    public Object get() {
        Object z6Var = this.f231023d;
        if (z6Var == null) {
            synchronized (this) {
                z6Var = this.f231023d;
                if (z6Var == null) {
                    z6Var = new z6();
                    this.f231023d = z6Var;
                }
            }
        }
        return (z6) z6Var;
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
        return "provider ".concat(z6.class.getName());
    }
}
