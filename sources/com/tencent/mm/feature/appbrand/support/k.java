package com.tencent.mm.feature.appbrand.support;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum k implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61980d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f61980d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f61980d;
                if (iVar == null) {
                    iVar = new i();
                    this.f61980d = iVar;
                }
            }
        }
        return (i) iVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return j.f61974a;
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
        return "provider ".concat(i.class.getName());
    }
}
