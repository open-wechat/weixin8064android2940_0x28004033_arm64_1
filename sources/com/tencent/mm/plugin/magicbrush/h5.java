package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum h5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139284d = null;

    h5() {
    }

    @Override // zq.q
    public Object get() {
        Object g5Var = this.f139284d;
        if (g5Var == null) {
            synchronized (this) {
                g5Var = this.f139284d;
                if (g5Var == null) {
                    g5Var = new g5();
                    this.f139284d = g5Var;
                }
            }
        }
        return (g5) g5Var;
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
        return "provider ".concat(g5.class.getName());
    }
}
