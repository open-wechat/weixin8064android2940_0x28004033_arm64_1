package com.tencent.mm.plugin.appbrand.appcache.predownload;

import java.util.Objects;

/* loaded from: classes4.dex */
public enum d1 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f71360d = null;

    d1() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f71360d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f71360d;
                if (obj == null) {
                    obj = b1.INSTANCE;
                    this.f71360d = obj;
                }
            }
        }
        return (b1) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c1.f71354a;
            case "creator":
                return b1.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "WeAppSyncCommand");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b1.class.getName());
    }
}
