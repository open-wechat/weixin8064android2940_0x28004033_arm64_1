package com.tencent.mm.plugin.appbrand.utils;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85252d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f85252d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f85252d;
                if (jVar == null) {
                    jVar = new j();
                    this.f85252d = jVar;
                }
            }
        }
        return (j) jVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k.f85242a;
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
        return "provider ".concat(j.class.getName());
    }
}
