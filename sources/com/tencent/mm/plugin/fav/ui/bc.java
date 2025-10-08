package com.tencent.mm.plugin.fav.ui;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum bc implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f94967d = null;

    bc() {
    }

    @Override // zq.q
    public Object get() {
        Object zbVar = this.f94967d;
        if (zbVar == null) {
            synchronized (this) {
                zbVar = this.f94967d;
                if (zbVar == null) {
                    zbVar = new zb();
                    this.f94967d = zbVar;
                }
            }
        }
        return (zb) zbVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return ac.f94906a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(zb.class.getName());
    }
}
