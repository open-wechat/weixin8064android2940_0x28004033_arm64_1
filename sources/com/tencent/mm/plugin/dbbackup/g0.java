package com.tencent.mm.plugin.dbbackup;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f91496d = null;

    g0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f91496d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f91496d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f91496d = e0Var;
                }
            }
        }
        return (e0) e0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return f0.f91491a;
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
        return "provider ".concat(e0.class.getName());
    }
}
