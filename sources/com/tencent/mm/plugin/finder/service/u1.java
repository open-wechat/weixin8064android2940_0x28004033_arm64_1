package com.tencent.mm.plugin.finder.service;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum u1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118786d = null;

    u1() {
    }

    @Override // zq.q
    public Object get() {
        Object t1Var = this.f118786d;
        if (t1Var == null) {
            synchronized (this) {
                t1Var = this.f118786d;
                if (t1Var == null) {
                    t1Var = new t1();
                    this.f118786d = t1Var;
                }
            }
        }
        return (t1) t1Var;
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
        return "provider ".concat(t1.class.getName());
    }
}
