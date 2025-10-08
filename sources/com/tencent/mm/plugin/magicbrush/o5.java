package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum o5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139348d = null;

    o5() {
    }

    @Override // zq.q
    public Object get() {
        Object n5Var = this.f139348d;
        if (n5Var == null) {
            synchronized (this) {
                n5Var = this.f139348d;
                if (n5Var == null) {
                    n5Var = new n5();
                    this.f139348d = n5Var;
                }
            }
        }
        return (n5) n5Var;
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
        return "provider ".concat(n5.class.getName());
    }
}
