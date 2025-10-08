package com.tencent.mm.plugin.fav;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f94726d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f94726d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f94726d;
                if (oVar == null) {
                    oVar = new o();
                    this.f94726d = oVar;
                }
            }
        }
        return (o) oVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return p.f94723a;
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
        return "provider ".concat(o.class.getName());
    }
}
