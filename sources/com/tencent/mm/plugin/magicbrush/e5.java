package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139196d = null;

    e5() {
    }

    @Override // zq.q
    public Object get() {
        Object d5Var = this.f139196d;
        if (d5Var == null) {
            synchronized (this) {
                d5Var = this.f139196d;
                if (d5Var == null) {
                    d5Var = new d5();
                    this.f139196d = d5Var;
                }
            }
        }
        return (d5) d5Var;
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
        return "provider ".concat(d5.class.getName());
    }
}
