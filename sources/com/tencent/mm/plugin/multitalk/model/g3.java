package com.tencent.mm.plugin.multitalk.model;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f141186d = null;

    g3() {
    }

    @Override // zq.q
    public Object get() {
        Object e3Var = this.f141186d;
        if (e3Var == null) {
            synchronized (this) {
                e3Var = this.f141186d;
                if (e3Var == null) {
                    e3Var = new e3();
                    this.f141186d = e3Var;
                }
            }
        }
        return (e3) e3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return f3.f141154a;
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
        return "provider ".concat(e3.class.getName());
    }
}
