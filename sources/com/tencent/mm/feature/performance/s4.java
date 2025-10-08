package com.tencent.mm.feature.performance;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63727d = null;

    s4() {
    }

    @Override // zq.q
    public Object get() {
        Object r4Var = this.f63727d;
        if (r4Var == null) {
            synchronized (this) {
                r4Var = this.f63727d;
                if (r4Var == null) {
                    r4Var = new r4();
                    this.f63727d = r4Var;
                }
            }
        }
        return (r4) r4Var;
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
        return "provider ".concat(r4.class.getName());
    }
}
