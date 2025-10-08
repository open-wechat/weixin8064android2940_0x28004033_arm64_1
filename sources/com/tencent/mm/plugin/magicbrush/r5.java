package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum r5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139377d = null;

    r5() {
    }

    @Override // zq.q
    public Object get() {
        Object q5Var = this.f139377d;
        if (q5Var == null) {
            synchronized (this) {
                q5Var = this.f139377d;
                if (q5Var == null) {
                    q5Var = new q5();
                    this.f139377d = q5Var;
                }
            }
        }
        return (q5) q5Var;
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
        return "provider ".concat(q5.class.getName());
    }
}
