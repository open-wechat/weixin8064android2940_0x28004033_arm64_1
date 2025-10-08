package com.tencent.mm.plugin.teenmode.ui;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f163064d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f163064d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f163064d;
                if (bVar == null) {
                    bVar = new b();
                    this.f163064d = bVar;
                }
            }
        }
        return (b) bVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c.f163046a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 1);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b.class.getName());
    }
}
