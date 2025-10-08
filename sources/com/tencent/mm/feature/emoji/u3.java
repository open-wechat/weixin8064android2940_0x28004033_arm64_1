package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum u3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62661d = null;

    u3() {
    }

    @Override // zq.q
    public Object get() {
        Object t3Var = this.f62661d;
        if (t3Var == null) {
            synchronized (this) {
                t3Var = this.f62661d;
                if (t3Var == null) {
                    t3Var = new t3();
                    this.f62661d = t3Var;
                }
            }
        }
        return (t3) t3Var;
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
        return "provider ".concat(t3.class.getName());
    }
}
