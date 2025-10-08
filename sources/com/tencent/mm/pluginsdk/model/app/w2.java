package com.tencent.mm.pluginsdk.model.app;

import java.util.Collections;

/* loaded from: classes.dex */
public enum w2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178886d = null;

    w2() {
    }

    @Override // zq.q
    public Object get() {
        Object v2Var = this.f178886d;
        if (v2Var == null) {
            synchronized (this) {
                v2Var = this.f178886d;
                if (v2Var == null) {
                    v2Var = new v2();
                    this.f178886d = v2Var;
                }
            }
        }
        return (v2) v2Var;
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
        return "provider ".concat(v2.class.getName());
    }
}
