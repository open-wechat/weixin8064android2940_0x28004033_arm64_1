package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum y1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62724d = null;

    y1() {
    }

    @Override // zq.q
    public Object get() {
        Object x1Var = this.f62724d;
        if (x1Var == null) {
            synchronized (this) {
                x1Var = this.f62724d;
                if (x1Var == null) {
                    x1Var = new x1();
                    this.f62724d = x1Var;
                }
            }
        }
        return (x1) x1Var;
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
        return "provider ".concat(x1.class.getName());
    }
}
