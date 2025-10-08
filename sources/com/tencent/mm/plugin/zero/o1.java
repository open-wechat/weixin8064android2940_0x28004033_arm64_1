package com.tencent.mm.plugin.zero;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178457d = null;

    o1() {
    }

    @Override // zq.q
    public Object get() {
        Object n1Var = this.f178457d;
        if (n1Var == null) {
            synchronized (this) {
                n1Var = this.f178457d;
                if (n1Var == null) {
                    n1Var = new n1();
                    this.f178457d = n1Var;
                }
            }
        }
        return (n1) n1Var;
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
        return "provider ".concat(n1.class.getName());
    }
}
