package com.tencent.mm.plugin.finder.service;

import java.util.Collections;

/* loaded from: classes.dex */
public enum m3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118705d = null;

    m3() {
    }

    @Override // zq.q
    public Object get() {
        Object l3Var = this.f118705d;
        if (l3Var == null) {
            synchronized (this) {
                l3Var = this.f118705d;
                if (l3Var == null) {
                    l3Var = new l3();
                    this.f118705d = l3Var;
                }
            }
        }
        return (l3) l3Var;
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
        return "provider ".concat(l3.class.getName());
    }
}
