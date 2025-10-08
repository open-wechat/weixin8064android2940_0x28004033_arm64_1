package com.tencent.mm.plugin.scanner;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum s0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f149820d = null;

    s0() {
    }

    @Override // zq.q
    public Object get() {
        Object p0Var = this.f149820d;
        if (p0Var == null) {
            synchronized (this) {
                p0Var = this.f149820d;
                if (p0Var == null) {
                    p0Var = new p0();
                    this.f149820d = p0Var;
                }
            }
        }
        return (p0) p0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return r0.f149816a;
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
        return "provider ".concat(p0.class.getName());
    }
}
