package com.tencent.mm.plugin.finder.service;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum p4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118734d = null;

    p4() {
    }

    @Override // zq.q
    public Object get() {
        Object o4Var = this.f118734d;
        if (o4Var == null) {
            synchronized (this) {
                o4Var = this.f118734d;
                if (o4Var == null) {
                    o4Var = new o4();
                    this.f118734d = o4Var;
                }
            }
        }
        return (o4) o4Var;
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
        return "provider ".concat(o4.class.getName());
    }
}
