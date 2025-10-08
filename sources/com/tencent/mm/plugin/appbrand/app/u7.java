package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes.dex */
public enum u7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70954d = null;

    u7() {
    }

    @Override // zq.q
    public Object get() {
        Object t7Var = this.f70954d;
        if (t7Var == null) {
            synchronized (this) {
                t7Var = this.f70954d;
                if (t7Var == null) {
                    t7Var = new t7();
                    this.f70954d = t7Var;
                }
            }
        }
        return (t7) t7Var;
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
        return "provider ".concat(t7.class.getName());
    }
}
