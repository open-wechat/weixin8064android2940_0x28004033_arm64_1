package nt0;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum fc implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314229d = null;

    fc() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f314229d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f314229d;
                if (obj == null) {
                    obj = cc.f314154a;
                    this.f314229d = obj;
                }
            }
        }
        return (dc) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return ec.f314203a;
            case "creator":
                return dc.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 10001) || Objects.equals(obj, 10002);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(dc.class.getName());
    }
}
