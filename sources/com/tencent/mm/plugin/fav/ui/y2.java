package com.tencent.mm.plugin.fav.ui;

import java.util.Collections;

/* loaded from: classes.dex */
public enum y2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f95936d = null;

    y2() {
    }

    @Override // zq.q
    public Object get() {
        Object x2Var = this.f95936d;
        if (x2Var == null) {
            synchronized (this) {
                x2Var = this.f95936d;
                if (x2Var == null) {
                    x2Var = new x2();
                    this.f95936d = x2Var;
                }
            }
        }
        return (x2) x2Var;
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
        return "provider ".concat(x2.class.getName());
    }
}
