package com.tencent.mm.smiley;

import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f182914d = null;

    u1() {
    }

    @Override // zq.q
    public Object get() {
        Object n1Var = this.f182914d;
        if (n1Var == null) {
            synchronized (this) {
                n1Var = this.f182914d;
                if (n1Var == null) {
                    n1Var = new n1();
                    this.f182914d = n1Var;
                }
            }
        }
        return (n1) n1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t1.f182908a;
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
        return Objects.equals(obj, MMTrimMemoryEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n1.class.getName());
    }
}
