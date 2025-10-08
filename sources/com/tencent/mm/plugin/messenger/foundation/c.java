package com.tencent.mm.plugin.messenger.foundation;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum c implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139856d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f139856d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f139856d;
                if (aVar == null) {
                    aVar = new a();
                    this.f139856d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return b.f139849a;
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
        return "provider ".concat(a.class.getName());
    }
}
