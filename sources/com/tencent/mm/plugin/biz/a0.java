package com.tencent.mm.plugin.biz;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f88437d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f88437d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f88437d;
                if (qVar == null) {
                    qVar = new q();
                    this.f88437d = qVar;
                }
            }
        }
        return (q) qVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return z.f88483a;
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
        return "provider ".concat(q.class.getName());
    }
}
