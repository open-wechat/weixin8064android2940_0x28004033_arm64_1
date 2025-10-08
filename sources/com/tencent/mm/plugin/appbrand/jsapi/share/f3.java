package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.message.OnAppBrandAppMessageRetransmitEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f78247d = null;

    f3() {
    }

    @Override // zq.q
    public Object get() {
        Object d3Var = this.f78247d;
        if (d3Var == null) {
            synchronized (this) {
                d3Var = this.f78247d;
                if (d3Var == null) {
                    d3Var = new d3();
                    this.f78247d = d3Var;
                }
            }
        }
        return (d3) d3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e3.f78238a;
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
        return Objects.equals(obj, OnAppBrandAppMessageRetransmitEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d3.class.getName());
    }
}
