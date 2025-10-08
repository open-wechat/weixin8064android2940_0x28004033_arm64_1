package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum h6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139287d = null;

    h6() {
    }

    @Override // zq.q
    public Object get() {
        Object g6Var = this.f139287d;
        if (g6Var == null) {
            synchronized (this) {
                g6Var = this.f139287d;
                if (g6Var == null) {
                    g6Var = new g6();
                    this.f139287d = g6Var;
                }
            }
        }
        return (g6) g6Var;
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
        return "provider ".concat(g6.class.getName());
    }
}
