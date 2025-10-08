package com.tencent.mm.plugin.appbrand;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum i9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f73929d = null;

    i9() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f73929d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f73929d;
                if (obj == null) {
                    obj = f9.f73625a;
                    this.f73929d = obj;
                }
            }
        }
        return (g9) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h9.f73842a;
            case "creator":
                return g9.class;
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
        return "provider ".concat(g9.class.getName());
    }
}
