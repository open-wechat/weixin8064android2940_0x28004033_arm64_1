package com.tencent.mm.feature.performance.scheduler;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63738d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f63738d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f63738d;
                if (cVar == null) {
                    cVar = new c();
                    this.f63738d = cVar;
                }
            }
        }
        return (c) cVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e.f63735a;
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
        return "provider ".concat(c.class.getName());
    }
}
