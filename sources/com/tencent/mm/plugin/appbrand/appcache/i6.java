package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.autogen.events.WxaPkgCDNDownloaderEventEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71204d = null;

    i6() {
    }

    @Override // zq.q
    public Object get() {
        Object g6Var = this.f71204d;
        if (g6Var == null) {
            synchronized (this) {
                g6Var = this.f71204d;
                if (g6Var == null) {
                    g6Var = new g6();
                    this.f71204d = g6Var;
                }
            }
        }
        return (g6) g6Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h6.f71172a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, WxaPkgCDNDownloaderEventEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g6.class.getName());
    }
}
