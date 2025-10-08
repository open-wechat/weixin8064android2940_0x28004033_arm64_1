package i14;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f266275d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f266275d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f266275d;
                if (wVar == null) {
                    wVar = new w();
                    this.f266275d = wVar;
                }
            }
        }
        return (w) wVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x.f266272a;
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
        return Objects.equals(obj, DynamicConfigUpdatedEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w.class.getName());
    }
}
