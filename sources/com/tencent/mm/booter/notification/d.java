package com.tencent.mm.booter.notification;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f60568d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f60568d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f60568d;
                if (bVar == null) {
                    bVar = new b();
                    this.f60568d = bVar;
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
                return c.f60565a;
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
