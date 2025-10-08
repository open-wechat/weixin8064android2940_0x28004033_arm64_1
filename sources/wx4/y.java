package wx4;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f418078d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f418078d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f418078d;
                if (wVar == null) {
                    wVar = new w();
                    this.f418078d = wVar;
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
                return x.f418075a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, RevokeMsgEvent.class);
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
