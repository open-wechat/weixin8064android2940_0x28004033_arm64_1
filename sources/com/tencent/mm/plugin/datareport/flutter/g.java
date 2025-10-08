package com.tencent.mm.plugin.datareport.flutter;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f91379d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object objAa = this.f91379d;
        if (objAa == null) {
            synchronized (this) {
                objAa = this.f91379d;
                if (objAa == null) {
                    objAa = e.aa();
                    this.f91379d = objAa;
                }
            }
        }
        return (e) objAa;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return f.f91376a;
            case "creator":
                return e.class;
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
        return "provider ".concat(e.class.getName());
    }
}
