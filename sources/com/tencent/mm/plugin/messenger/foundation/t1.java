package com.tencent.mm.plugin.messenger.foundation;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum t1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139933d = null;

    t1() {
    }

    @Override // zq.q
    public Object get() {
        Object r1Var = this.f139933d;
        if (r1Var == null) {
            synchronized (this) {
                r1Var = this.f139933d;
                if (r1Var == null) {
                    r1Var = new r1();
                    this.f139933d = r1Var;
                }
            }
        }
        return (r1) r1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return s1.f139928a;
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
        return "provider ".concat(r1.class.getName());
    }
}
