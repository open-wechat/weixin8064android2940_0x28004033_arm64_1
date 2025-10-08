package com.tencent.mm.plugin.finder.service;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum s4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118761d = null;

    s4() {
    }

    @Override // zq.q
    public Object get() {
        Object r4Var = this.f118761d;
        if (r4Var == null) {
            synchronized (this) {
                r4Var = this.f118761d;
                if (r4Var == null) {
                    r4Var = new r4();
                    this.f118761d = r4Var;
                }
            }
        }
        return (r4) r4Var;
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
        return "provider ".concat(r4.class.getName());
    }
}
