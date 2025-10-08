package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62721d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f62721d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f62721d;
                if (xVar == null) {
                    xVar = new x();
                    this.f62721d = xVar;
                }
            }
        }
        return (x) xVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x.class.getName());
    }
}
