package com.tencent.mm.plugin.finder.service;

import java.util.Collections;

/* loaded from: classes.dex */
public enum w4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118807d = null;

    w4() {
    }

    @Override // zq.q
    public Object get() {
        Object v4Var = this.f118807d;
        if (v4Var == null) {
            synchronized (this) {
                v4Var = this.f118807d;
                if (v4Var == null) {
                    v4Var = new v4();
                    this.f118807d = v4Var;
                }
            }
        }
        return (v4) v4Var;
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
        return "provider ".concat(v4.class.getName());
    }
}
