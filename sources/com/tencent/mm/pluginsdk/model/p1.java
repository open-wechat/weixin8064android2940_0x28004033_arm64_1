package com.tencent.mm.pluginsdk.model;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum p1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f179099d = null;

    p1() {
    }

    @Override // zq.q
    public Object get() {
        Object o1Var = this.f179099d;
        if (o1Var == null) {
            synchronized (this) {
                o1Var = this.f179099d;
                if (o1Var == null) {
                    o1Var = new o1();
                    this.f179099d = o1Var;
                }
            }
        }
        return (o1) o1Var;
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
        return "provider ".concat(o1.class.getName());
    }
}
