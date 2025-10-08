package bw0;

import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f18574d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f18574d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f18574d;
                if (mVar == null) {
                    mVar = new m();
                    this.f18574d = mVar;
                }
            }
        }
        return (m) mVar;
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
        return Objects.equals(obj, Integer.valueOf(u1.CTRL_INDEX)) || Objects.equals(obj, 150);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m.class.getName());
    }
}
