package com.tencent.mm.vfs;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum j7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f199705d = null;

    j7() {
    }

    @Override // zq.q
    public Object get() {
        Object h7Var = this.f199705d;
        if (h7Var == null) {
            synchronized (this) {
                h7Var = this.f199705d;
                if (h7Var == null) {
                    h7Var = new h7();
                    this.f199705d = h7Var;
                }
            }
        }
        return (h7) h7Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return i7.f199693a;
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
        return "provider ".concat(h7.class.getName());
    }
}
