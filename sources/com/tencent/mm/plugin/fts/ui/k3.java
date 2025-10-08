package com.tencent.mm.plugin.fts.ui;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum k3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f129800d = null;

    k3() {
    }

    @Override // zq.q
    public Object get() {
        Object i3Var = this.f129800d;
        if (i3Var == null) {
            synchronized (this) {
                i3Var = this.f129800d;
                if (i3Var == null) {
                    i3Var = new i3();
                    this.f129800d = i3Var;
                }
            }
        }
        return (i3) i3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return j3.f129790a;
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
        return "provider ".concat(i3.class.getName());
    }
}
