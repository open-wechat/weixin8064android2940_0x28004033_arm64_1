package com.tencent.mm.plugin.messenger.foundation;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139906d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f139906d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f139906d;
                if (lVar == null) {
                    lVar = new l();
                    this.f139906d = lVar;
                }
            }
        }
        return (l) lVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return m.f139898a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l.class.getName());
    }
}
