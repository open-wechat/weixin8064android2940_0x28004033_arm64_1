package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.autogen.events.ExptChangeEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70747d = null;

    f2() {
    }

    @Override // zq.q
    public Object get() {
        Object o1Var = this.f70747d;
        if (o1Var == null) {
            synchronized (this) {
                o1Var = this.f70747d;
                if (o1Var == null) {
                    o1Var = new o1();
                    this.f70747d = o1Var;
                }
            }
        }
        return (o1) o1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e2.f70727a;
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
        return Objects.equals(obj, ExptChangeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o1.class.getName());
    }
}
