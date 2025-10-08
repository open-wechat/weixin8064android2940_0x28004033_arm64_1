package com.tencent.mm.feature.finder.live;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63152d = null;

    x4() {
    }

    @Override // zq.q
    public Object get() {
        Object v4Var = this.f63152d;
        if (v4Var == null) {
            synchronized (this) {
                v4Var = this.f63152d;
                if (v4Var == null) {
                    v4Var = new v4();
                    this.f63152d = v4Var;
                }
            }
        }
        return (v4) v4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return w4.f63131a;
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
        return "provider ".concat(v4.class.getName());
    }
}
