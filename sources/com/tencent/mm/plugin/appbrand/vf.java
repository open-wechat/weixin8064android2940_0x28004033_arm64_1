package com.tencent.mm.plugin.appbrand;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum vf implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85609d = null;

    vf() {
    }

    @Override // zq.q
    public Object get() {
        Object ufVar = this.f85609d;
        if (ufVar == null) {
            synchronized (this) {
                ufVar = this.f85609d;
                if (ufVar == null) {
                    ufVar = new uf();
                    this.f85609d = ufVar;
                }
            }
        }
        return (uf) ufVar;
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
        return Objects.equals(obj, 1);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(uf.class.getName());
    }
}
