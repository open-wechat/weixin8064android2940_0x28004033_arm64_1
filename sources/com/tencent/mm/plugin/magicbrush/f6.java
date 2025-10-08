package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139208d = null;

    f6() {
    }

    @Override // zq.q
    public Object get() {
        Object e6Var = this.f139208d;
        if (e6Var == null) {
            synchronized (this) {
                e6Var = this.f139208d;
                if (e6Var == null) {
                    e6Var = new e6();
                    this.f139208d = e6Var;
                }
            }
        }
        return (e6) e6Var;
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
        return "provider ".concat(e6.class.getName());
    }
}
