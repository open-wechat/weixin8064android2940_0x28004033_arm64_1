package ea1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f219974d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f219974d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f219974d;
                if (obj == null) {
                    obj = c.f219970d;
                    this.f219974d = obj;
                }
            }
        }
        return (c) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return d.f219971a;
            case "creator":
                return f.class;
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
        return "provider ".concat(c.class.getName());
    }
}
