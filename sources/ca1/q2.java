package ca1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum q2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21208d = null;

    q2() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f21208d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f21208d;
                if (obj == null) {
                    obj = o2.INSTANCE;
                    this.f21208d = obj;
                }
            }
        }
        return (o2) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return p2.f21204a;
            case "creator":
                return o2.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "UpdateWxaUserSwitchNotify");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o2.class.getName());
    }
}
