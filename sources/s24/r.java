package s24;

import com.tencent.mm.autogen.events.ResendVoiceRemindMsgEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f351518d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f351518d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f351518d;
                if (qVar == null) {
                    qVar = new q();
                    this.f351518d = qVar;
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
        return Objects.equals(obj, ResendVoiceRemindMsgEvent.class);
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
