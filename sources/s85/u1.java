package s85;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f354005d = null;

    u1() {
    }

    @Override // zq.q
    public Object get() {
        Object t1Var = this.f354005d;
        if (t1Var == null) {
            synchronized (this) {
                t1Var = this.f354005d;
                if (t1Var == null) {
                    t1Var = new t1();
                    this.f354005d = t1Var;
                }
            }
        }
        return (t1) t1Var;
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
        return "provider ".concat(t1.class.getName());
    }
}
