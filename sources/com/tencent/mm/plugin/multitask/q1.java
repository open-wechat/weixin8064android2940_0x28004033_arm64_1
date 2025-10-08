package com.tencent.mm.plugin.multitask;

import java.util.Collections;

/* loaded from: classes.dex */
public enum q1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f141688d = null;

    q1() {
    }

    @Override // zq.q
    public Object get() {
        Object p1Var = this.f141688d;
        if (p1Var == null) {
            synchronized (this) {
                p1Var = this.f141688d;
                if (p1Var == null) {
                    p1Var = new p1();
                    this.f141688d = p1Var;
                }
            }
        }
        return (p1) p1Var;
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
        return "provider ".concat(p1.class.getName());
    }
}
