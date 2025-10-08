package com.tencent.mm.booter;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f60672d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f60672d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f60672d;
                if (tVar == null) {
                    tVar = new t();
                    this.f60672d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return u.f60667a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
