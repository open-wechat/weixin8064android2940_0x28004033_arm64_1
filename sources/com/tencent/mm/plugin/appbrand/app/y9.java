package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes.dex */
public enum y9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70999d = null;

    y9() {
    }

    @Override // zq.q
    public Object get() {
        Object x9Var = this.f70999d;
        if (x9Var == null) {
            synchronized (this) {
                x9Var = this.f70999d;
                if (x9Var == null) {
                    x9Var = new x9();
                    this.f70999d = x9Var;
                }
            }
        }
        return (x9) x9Var;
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
        return "provider ".concat(x9.class.getName());
    }
}
