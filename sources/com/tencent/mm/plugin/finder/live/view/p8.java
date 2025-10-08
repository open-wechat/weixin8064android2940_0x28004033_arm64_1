package com.tencent.mm.plugin.finder.live.view;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum p8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f110215d = null;

    p8() {
    }

    @Override // zq.q
    public Object get() {
        Object n8Var = this.f110215d;
        if (n8Var == null) {
            synchronized (this) {
                n8Var = this.f110215d;
                if (n8Var == null) {
                    n8Var = new n8();
                    this.f110215d = n8Var;
                }
            }
        }
        return (n8) n8Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return o8.f110188a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 21);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n8.class.getName());
    }
}
