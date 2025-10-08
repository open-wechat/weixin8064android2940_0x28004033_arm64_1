package com.tencent.mm.plugin.luckymoney.model;

import java.util.Collections;

/* loaded from: classes.dex */
public enum s2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f136872d = null;

    s2() {
    }

    @Override // zq.q
    public Object get() {
        Object r2Var = this.f136872d;
        if (r2Var == null) {
            synchronized (this) {
                r2Var = this.f136872d;
                if (r2Var == null) {
                    r2Var = new r2();
                    this.f136872d = r2Var;
                }
            }
        }
        return (r2) r2Var;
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
        return "provider ".concat(r2.class.getName());
    }
}
