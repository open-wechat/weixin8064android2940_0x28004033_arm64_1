package eu1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum g implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f223982d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f223982d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f223982d;
                if (eVar == null) {
                    eVar = new e();
                    this.f223982d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f.f223979a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "emotionstore");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e.class.getName());
    }
}
