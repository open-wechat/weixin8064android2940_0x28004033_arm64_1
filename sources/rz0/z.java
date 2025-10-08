package rz0;

import com.tencent.mm.autogen.events.FMessageMobileFilterEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f351058d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f351058d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f351058d;
                if (xVar == null) {
                    xVar = new x();
                    this.f351058d = xVar;
                }
            }
        }
        return (x) xVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y.f351054a;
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
        return Objects.equals(obj, FMessageMobileFilterEvent.class);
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
