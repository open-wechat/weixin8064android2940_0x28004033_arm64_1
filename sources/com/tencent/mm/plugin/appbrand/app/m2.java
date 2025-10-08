package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes.dex */
public enum m2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70837d = null;

    m2() {
    }

    @Override // zq.q
    public Object get() {
        Object l2Var = this.f70837d;
        if (l2Var == null) {
            synchronized (this) {
                l2Var = this.f70837d;
                if (l2Var == null) {
                    l2Var = new l2();
                    this.f70837d = l2Var;
                }
            }
        }
        return (l2) l2Var;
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
        return "provider ".concat(l2.class.getName());
    }
}
