package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum c4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62389d = null;

    c4() {
    }

    @Override // zq.q
    public Object get() {
        Object b4Var = this.f62389d;
        if (b4Var == null) {
            synchronized (this) {
                b4Var = this.f62389d;
                if (b4Var == null) {
                    b4Var = new b4();
                    this.f62389d = b4Var;
                }
            }
        }
        return (b4) b4Var;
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
        return "provider ".concat(b4.class.getName());
    }
}
