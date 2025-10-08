package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum ha implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70783d = null;

    ha() {
    }

    @Override // zq.q
    public Object get() {
        Object baVar = this.f70783d;
        if (baVar == null) {
            synchronized (this) {
                baVar = this.f70783d;
                if (baVar == null) {
                    baVar = new ba();
                    this.f70783d = baVar;
                }
            }
        }
        return (ba) baVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return ga.f70765a;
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
        return "provider ".concat(ba.class.getName());
    }
}
