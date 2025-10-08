package com.tencent.mm.insane_statistic;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f64318d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f64318d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f64318d;
                if (kVar == null) {
                    kVar = new k();
                    this.f64318d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return m.f64315a;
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
        return "provider ".concat(k.class.getName());
    }
}
