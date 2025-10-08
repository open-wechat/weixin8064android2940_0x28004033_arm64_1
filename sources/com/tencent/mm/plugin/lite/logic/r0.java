package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f135393d = null;

    r0() {
    }

    @Override // zq.q
    public Object get() {
        Object p0Var = this.f135393d;
        if (p0Var == null) {
            synchronized (this) {
                p0Var = this.f135393d;
                if (p0Var == null) {
                    p0Var = new p0();
                    this.f135393d = p0Var;
                }
            }
        }
        return (p0) p0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return q0.f135384a;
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
        return Objects.equals(obj, GetA8KeyRedirectEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p0.class.getName());
    }
}
