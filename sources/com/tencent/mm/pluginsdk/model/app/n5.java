package com.tencent.mm.pluginsdk.model.app;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178755d = null;

    n5() {
    }

    @Override // zq.q
    public Object get() {
        Object l5Var = this.f178755d;
        if (l5Var == null) {
            synchronized (this) {
                l5Var = this.f178755d;
                if (l5Var == null) {
                    l5Var = new l5();
                    this.f178755d = l5Var;
                }
            }
        }
        return (l5) l5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return m5.f178743a;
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
        return "provider ".concat(l5.class.getName());
    }
}
