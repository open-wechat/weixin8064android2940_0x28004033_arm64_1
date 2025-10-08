package com.tencent.mm.modelavatar;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f66330d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f66330d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f66330d;
                if (bVar == null) {
                    bVar = new b();
                    this.f66330d = bVar;
                }
            }
        }
        return (b) bVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return c.f66324a;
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
        return "provider ".concat(b.class.getName());
    }
}
