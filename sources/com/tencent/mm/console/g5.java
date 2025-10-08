package com.tencent.mm.console;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61724d = null;

    g5() {
    }

    @Override // zq.q
    public Object get() {
        Object f5Var = this.f61724d;
        if (f5Var == null) {
            synchronized (this) {
                f5Var = this.f61724d;
                if (f5Var == null) {
                    f5Var = new f5();
                    this.f61724d = f5Var;
                }
            }
        }
        return (f5) f5Var;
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
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f5.class.getName());
    }
}
