package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71140d = null;

    f4() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f71140d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f71140d;
                if (obj == null) {
                    obj = c4.f71097d;
                    this.f71140d = obj;
                }
            }
        }
        return (c4) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e4.f71128a;
            case "creator":
                return d4.class;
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
        return "provider ".concat(c4.class.getName());
    }
}
