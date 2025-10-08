package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum u5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139410d = null;

    u5() {
    }

    @Override // zq.q
    public Object get() {
        Object t5Var = this.f139410d;
        if (t5Var == null) {
            synchronized (this) {
                t5Var = this.f139410d;
                if (t5Var == null) {
                    t5Var = new t5();
                    this.f139410d = t5Var;
                }
            }
        }
        return (t5) t5Var;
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
        return "provider ".concat(t5.class.getName());
    }
}
