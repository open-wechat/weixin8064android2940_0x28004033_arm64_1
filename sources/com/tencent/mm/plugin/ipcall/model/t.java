package com.tencent.mm.plugin.ipcall.model;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f134048d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f134048d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f134048d;
                if (rVar == null) {
                    rVar = new r();
                    this.f134048d = rVar;
                }
            }
        }
        return (r) rVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return s.f134045a;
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
        return "provider ".concat(r.class.getName());
    }
}
