package com.tencent.mm.modelstat;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f67346d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f67346d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f67346d;
                if (obj == null) {
                    String str = w.f67460d;
                    obj = a0.f67341a;
                    this.f67346d = obj;
                }
            }
        }
        return (w) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b0.f67342a;
            case "creator":
                return w.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 9998);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w.class.getName());
    }
}
