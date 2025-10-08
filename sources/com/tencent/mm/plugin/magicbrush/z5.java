package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes.dex */
public enum z5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139456d = null;

    z5() {
    }

    @Override // zq.q
    public Object get() {
        Object y5Var = this.f139456d;
        if (y5Var == null) {
            synchronized (this) {
                y5Var = this.f139456d;
                if (y5Var == null) {
                    y5Var = new y5();
                    this.f139456d = y5Var;
                }
            }
        }
        return (y5) y5Var;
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
        return "provider ".concat(y5.class.getName());
    }
}
