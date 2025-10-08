package com.tencent.mm.plugin.webview.luggage;

import java.util.Collections;

/* loaded from: classes.dex */
public enum b implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f172113d = null;

    b() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f172113d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f172113d;
                if (aVar == null) {
                    aVar = new a();
                    this.f172113d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a.class.getName());
    }
}
