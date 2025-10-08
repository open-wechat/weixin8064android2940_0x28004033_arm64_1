package ca1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum j1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21168d = null;

    j1() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f21168d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f21168d;
                if (obj == null) {
                    obj = h1.INSTANCE;
                    this.f21168d = obj;
                }
            }
        }
        return (h1) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return i1.f21159a;
            case "creator":
                return h1.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "wxaapp_msgchannel");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h1.class.getName());
    }
}
