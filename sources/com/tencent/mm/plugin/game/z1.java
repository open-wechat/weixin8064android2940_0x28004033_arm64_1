package com.tencent.mm.plugin.game;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f133529d = null;

    z1() {
    }

    @Override // zq.q
    public Object get() {
        Object v1Var = this.f133529d;
        if (v1Var == null) {
            synchronized (this) {
                v1Var = this.f133529d;
                if (v1Var == null) {
                    v1Var = new v1();
                    this.f133529d = v1Var;
                }
            }
        }
        return (v1) v1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return y1.f133524a;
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
        return "provider ".concat(v1.class.getName());
    }
}
