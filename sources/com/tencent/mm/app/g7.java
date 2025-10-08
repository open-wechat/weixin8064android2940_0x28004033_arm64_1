package com.tencent.mm.app;

import java.util.Collections;

/* loaded from: classes.dex */
public enum g7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f50824d = null;

    g7() {
    }

    @Override // zq.q
    public Object get() {
        Object f7Var = this.f50824d;
        if (f7Var == null) {
            synchronized (this) {
                f7Var = this.f50824d;
                if (f7Var == null) {
                    f7Var = new f7();
                    this.f50824d = f7Var;
                }
            }
        }
        return (f7) f7Var;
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
        return "provider ".concat(f7.class.getName());
    }
}
