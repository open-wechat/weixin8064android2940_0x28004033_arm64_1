package com.tencent.mm.plugin.game.luggage;

import java.util.Collections;

/* loaded from: classes.dex */
public enum g0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f131145d = null;

    g0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f131145d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f131145d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f131145d = e0Var;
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
                return f0.f131141a;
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
        return "provider ".concat(e0.class.getName());
    }
}
