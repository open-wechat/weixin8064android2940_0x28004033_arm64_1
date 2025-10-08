package com.tencent.mm.plugin.messenger.foundation;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139955d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f139955d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f139955d;
                if (uVar == null) {
                    uVar = new u();
                    this.f139955d = uVar;
                }
            }
        }
        return (u) uVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return v.f139949a;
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
        return "provider ".concat(u.class.getName());
    }
}
