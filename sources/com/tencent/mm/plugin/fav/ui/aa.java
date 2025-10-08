package com.tencent.mm.plugin.fav.ui;

import java.util.Collections;

/* loaded from: classes.dex */
public enum aa implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f94905d = null;

    aa() {
    }

    @Override // zq.q
    public Object get() {
        Object z9Var = this.f94905d;
        if (z9Var == null) {
            synchronized (this) {
                z9Var = this.f94905d;
                if (z9Var == null) {
                    z9Var = new z9();
                    this.f94905d = z9Var;
                }
            }
        }
        return (z9) z9Var;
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
        return "provider ".concat(z9.class.getName());
    }
}
