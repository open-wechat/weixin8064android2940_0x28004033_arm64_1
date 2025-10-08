package com.tencent.mm.plugin.appbrand.report;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum i0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f82794d = null;

    i0() {
    }

    @Override // zq.q
    public Object get() {
        Object h0Var = this.f82794d;
        if (h0Var == null) {
            synchronized (this) {
                h0Var = this.f82794d;
                if (h0Var == null) {
                    h0Var = new h0();
                    this.f82794d = h0Var;
                }
            }
        }
        return (h0) h0Var;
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
        return "provider ".concat(h0.class.getName());
    }
}
