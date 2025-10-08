package com.tencent.mm.feature.lite;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum l1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63288d = null;

    l1() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f63288d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f63288d;
                if (iVar == null) {
                    iVar = new i();
                    this.f63288d = iVar;
                }
            }
        }
        return (i) iVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return j1.f63273a;
            case "onProcess":
                return k1.f63284a;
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
        return "provider ".concat(i.class.getName());
    }
}
