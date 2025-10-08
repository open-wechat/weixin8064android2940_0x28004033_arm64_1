package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum pa implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62579d = null;

    pa() {
    }

    @Override // zq.q
    public Object get() {
        Object naVar = this.f62579d;
        if (naVar == null) {
            synchronized (this) {
                naVar = this.f62579d;
                if (naVar == null) {
                    naVar = new na();
                    this.f62579d = naVar;
                }
            }
        }
        return (na) naVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return oa.f62560a;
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
        return "provider ".concat(na.class.getName());
    }
}
