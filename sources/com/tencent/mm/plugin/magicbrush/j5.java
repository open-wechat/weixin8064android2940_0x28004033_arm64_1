package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum j5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139299d = null;

    j5() {
    }

    @Override // zq.q
    public Object get() {
        Object i5Var = this.f139299d;
        if (i5Var == null) {
            synchronized (this) {
                i5Var = this.f139299d;
                if (i5Var == null) {
                    i5Var = new i5();
                    this.f139299d = i5Var;
                }
            }
        }
        return (i5) i5Var;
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
        return "provider ".concat(i5.class.getName());
    }
}
