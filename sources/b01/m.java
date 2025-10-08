package b01;

import com.tencent.mm.autogen.events.WebViewUIDestroyEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f10535d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f10535d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f10535d;
                if (kVar == null) {
                    kVar = new k();
                    this.f10535d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l.f10532a;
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
        return Objects.equals(obj, WebViewUIDestroyEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
