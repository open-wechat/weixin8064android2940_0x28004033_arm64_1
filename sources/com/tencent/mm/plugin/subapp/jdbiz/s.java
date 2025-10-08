package com.tencent.mm.plugin.subapp.jdbiz;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f162261d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f162261d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f162261d;
                if (qVar == null) {
                    qVar = new q();
                    this.f162261d = qVar;
                }
            }
        }
        return (q) qVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return r.f162258a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(q.class.getName());
    }
}
