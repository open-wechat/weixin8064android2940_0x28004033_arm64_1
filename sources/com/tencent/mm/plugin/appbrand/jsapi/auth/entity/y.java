package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f75066d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f75066d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f75066d;
                if (wVar == null) {
                    wVar = new w();
                    this.f75066d = wVar;
                }
            }
        }
        return (w) wVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return x.f75063a;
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
        return "provider ".concat(w.class.getName());
    }
}
