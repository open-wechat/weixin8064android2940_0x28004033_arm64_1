package com.tencent.mm.plugin.finder.storage;

import java.util.Collections;

/* loaded from: classes.dex */
public enum bd0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f119402d = null;

    bd0() {
    }

    @Override // zq.q
    public Object get() {
        Object ad0Var = this.f119402d;
        if (ad0Var == null) {
            synchronized (this) {
                ad0Var = this.f119402d;
                if (ad0Var == null) {
                    ad0Var = new ad0();
                    this.f119402d = ad0Var;
                }
            }
        }
        return (ad0) ad0Var;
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
        return "provider ".concat(ad0.class.getName());
    }
}
