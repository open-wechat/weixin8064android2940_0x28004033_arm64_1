package com.tencent.mm.booter.notification;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f60564d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f60564d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f60564d;
                if (zVar == null) {
                    zVar = new z();
                    this.f60564d = zVar;
                }
            }
        }
        return (z) zVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return a0.f60561a;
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
        return "provider ".concat(z.class.getName());
    }
}
