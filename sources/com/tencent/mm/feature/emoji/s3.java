package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum s3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62627d = null;

    s3() {
    }

    @Override // zq.q
    public Object get() {
        Object r3Var = this.f62627d;
        if (r3Var == null) {
            synchronized (this) {
                r3Var = this.f62627d;
                if (r3Var == null) {
                    r3Var = new r3();
                    this.f62627d = r3Var;
                }
            }
        }
        return (r3) r3Var;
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
        return "provider ".concat(r3.class.getName());
    }
}
