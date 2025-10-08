package com.tencent.mm.plugin.subapp.jdbiz;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f162233d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f162233d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f162233d;
                if (lVar == null) {
                    lVar = new l();
                    this.f162233d = lVar;
                }
            }
        }
        return (l) lVar;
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
        return Objects.equals(obj, "jd");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l.class.getName());
    }
}
