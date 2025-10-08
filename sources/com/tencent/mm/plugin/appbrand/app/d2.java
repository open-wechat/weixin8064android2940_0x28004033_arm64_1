package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum d2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70713d = null;

    d2() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f70713d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f70713d;
                if (obj == null) {
                    obj = a2.f70660d;
                    this.f70713d = obj;
                }
            }
        }
        return (a2) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return c2.f70695a;
            case "creator":
                return b2.class;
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
        return "provider ".concat(a2.class.getName());
    }
}
