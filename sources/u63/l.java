package u63;

import com.tencent.mm.autogen.events.SnsRemuxTaskEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes4.dex */
public enum l implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f370282d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f370282d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f370282d;
                if (kVar == null) {
                    kVar = new k();
                    this.f370282d = kVar;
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
        return Objects.equals(obj, SnsRemuxTaskEvent.class);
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
