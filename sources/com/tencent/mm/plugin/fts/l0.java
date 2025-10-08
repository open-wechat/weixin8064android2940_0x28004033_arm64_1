package com.tencent.mm.plugin.fts;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f129236d = null;

    l0() {
    }

    @Override // zq.q
    public Object get() {
        Object d0Var = this.f129236d;
        if (d0Var == null) {
            synchronized (this) {
                d0Var = this.f129236d;
                if (d0Var == null) {
                    d0Var = new d0();
                    this.f129236d = d0Var;
                }
            }
        }
        return (d0) d0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k0.f129233a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d0.class.getName());
    }
}
