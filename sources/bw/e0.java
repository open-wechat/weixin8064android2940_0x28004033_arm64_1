package bw;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f18467d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object d0Var = this.f18467d;
        if (d0Var == null) {
            synchronized (this) {
                d0Var = this.f18467d;
                if (d0Var == null) {
                    d0Var = new d0();
                    this.f18467d = d0Var;
                }
            }
        }
        return (d0) d0Var;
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
        return "provider ".concat(d0.class.getName());
    }
}
