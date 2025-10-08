package ak;

import com.tencent.mm.autogen.events.ExtVoiceFileNameToMsgIdEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f4062d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f4062d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f4062d;
                if (qVar == null) {
                    qVar = new q();
                    this.f4062d = qVar;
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
                return r.f4058a;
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
        return Objects.equals(obj, ExtVoiceFileNameToMsgIdEvent.class);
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
