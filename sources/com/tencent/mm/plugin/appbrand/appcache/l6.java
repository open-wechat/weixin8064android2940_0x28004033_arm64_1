package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.autogen.events.WxaPkgPreConnectCDNEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71254d = null;

    l6() {
    }

    @Override // zq.q
    public Object get() {
        Object j6Var = this.f71254d;
        if (j6Var == null) {
            synchronized (this) {
                j6Var = this.f71254d;
                if (j6Var == null) {
                    j6Var = new j6();
                    this.f71254d = j6Var;
                }
            }
        }
        return (j6) j6Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k6.f71241a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, WxaPkgPreConnectCDNEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j6.class.getName());
    }
}
