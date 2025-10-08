package com.tencent.mm.pluginsdk.res.downloader.model;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f179378d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object d0Var = this.f179378d;
        if (d0Var == null) {
            synchronized (this) {
                d0Var = this.f179378d;
                if (d0Var == null) {
                    d0Var = new d0();
                    this.f179378d = d0Var;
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
                return e0.f179373a;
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
