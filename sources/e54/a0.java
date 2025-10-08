package e54;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f218677d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f218677d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f218677d;
                if (obj == null) {
                    obj = x.f218689d;
                    this.f218677d = obj;
                }
            }
        }
        return (x) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return y.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "modtextstatus") || Objects.equals(obj, "textstatuslike") || Objects.equals(obj, "textstatusreference") || Objects.equals(obj, "textstatusiconconfigrefresh") || Objects.equals(obj, "textstatuscomment") || Objects.equals(obj, 6284) || Objects.equals(obj, 5215) || Objects.equals(obj, 6253) || Objects.equals(obj, 4099);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x.class.getName());
    }
}
