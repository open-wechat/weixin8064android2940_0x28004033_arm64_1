package up3;

import com.tencent.mm.autogen.events.VoipCustomEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f374720d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f374720d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f374720d;
                if (qVar == null) {
                    qVar = new q();
                    this.f374720d = qVar;
                }
            }
        }
        return (q) qVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r.f374717a;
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
        return Objects.equals(obj, VoipCustomEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q.class.getName());
    }
}
