package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum fa implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70751d = null;

    fa() {
    }

    @Override // zq.q
    public Object get() {
        Object aaVar = this.f70751d;
        if (aaVar == null) {
            synchronized (this) {
                aaVar = this.f70751d;
                if (aaVar == null) {
                    aaVar = new aa();
                    this.f70751d = aaVar;
                }
            }
        }
        return (aa) aaVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return ea.f70736a;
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
        return "provider ".concat(aa.class.getName());
    }
}
