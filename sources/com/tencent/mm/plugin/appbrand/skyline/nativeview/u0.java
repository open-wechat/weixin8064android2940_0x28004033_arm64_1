package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import java.util.Collections;

/* loaded from: classes.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f83756d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object s0Var = this.f83756d;
        if (s0Var == null) {
            synchronized (this) {
                s0Var = this.f83756d;
                if (s0Var == null) {
                    s0Var = new s0();
                    this.f83756d = s0Var;
                }
            }
        }
        return (s0) s0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return t0.f83753a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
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
        return "provider ".concat(s0.class.getName());
    }
}
