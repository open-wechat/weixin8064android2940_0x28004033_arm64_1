package ac0;

import com.tencent.mm.autogen.events.WxaPkgDownloadCompleteNotifyEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2200d = null;

    d1() {
    }

    @Override // zq.q
    public Object get() {
        Object c1Var = this.f2200d;
        if (c1Var == null) {
            synchronized (this) {
                c1Var = this.f2200d;
                if (c1Var == null) {
                    c1Var = new c1();
                    this.f2200d = c1Var;
                }
            }
        }
        return (c1) c1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return Objects.equals(obj, WxaPkgDownloadCompleteNotifyEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c1.class.getName());
    }
}
