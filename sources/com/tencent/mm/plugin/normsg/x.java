package com.tencent.mm.plugin.normsg;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f143601d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f143601d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f143601d;
                if (uVar == null) {
                    uVar = new u();
                    this.f143601d = uVar;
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
                return v.f143597a;
            case "onProcess":
                return w.f143598a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u.class.getName());
    }
}
