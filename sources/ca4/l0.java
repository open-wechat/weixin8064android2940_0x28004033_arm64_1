package ca4;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21403d = null;

    l0() {
    }

    @Override // zq.q
    public Object get() {
        Object i0Var = this.f21403d;
        if (i0Var == null) {
            synchronized (this) {
                i0Var = this.f21403d;
                if (i0Var == null) {
                    i0Var = new i0();
                    this.f21403d = i0Var;
                }
            }
        }
        return (i0) i0Var;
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
        return "provider ".concat(i0.class.getName());
    }
}
