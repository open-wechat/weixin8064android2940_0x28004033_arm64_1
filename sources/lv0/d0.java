package lv0;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum d0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f300824d = null;

    d0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f300824d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f300824d;
                if (obj == null) {
                    obj = a0.f300810a;
                    this.f300824d = obj;
                }
            }
        }
        return (b0) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c0.f300819a;
            case "creator":
                return b0.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX)) || Objects.equals(obj, 806);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b0.class.getName());
    }
}
