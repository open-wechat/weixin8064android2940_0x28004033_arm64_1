package com.tencent.mm.udr;

import java.util.Collections;

/* loaded from: classes.dex */
public enum s0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f184924d = null;

    s0() {
    }

    @Override // zq.q
    public Object get() {
        Object r0Var = this.f184924d;
        if (r0Var == null) {
            synchronized (this) {
                r0Var = this.f184924d;
                if (r0Var == null) {
                    r0Var = new r0();
                    this.f184924d = r0Var;
                }
            }
        }
        return (r0) r0Var;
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
        return "provider ".concat(r0.class.getName());
    }
}
