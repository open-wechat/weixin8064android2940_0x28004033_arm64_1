package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum x0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62710d = null;

    x0() {
    }

    @Override // zq.q
    public Object get() {
        Object w0Var = this.f62710d;
        if (w0Var == null) {
            synchronized (this) {
                w0Var = this.f62710d;
                if (w0Var == null) {
                    w0Var = new w0();
                    this.f62710d = w0Var;
                }
            }
        }
        return (w0) w0Var;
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
        return "provider ".concat(w0.class.getName());
    }
}
