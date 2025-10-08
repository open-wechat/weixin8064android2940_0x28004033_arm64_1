package m84;

import com.tencent.mm.autogen.events.TingChatRoomStateActionEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f303570d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f303570d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f303570d;
                if (eVar == null) {
                    eVar = new e();
                    this.f303570d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f.f303567a;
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
        return Objects.equals(obj, TingChatRoomStateActionEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e.class.getName());
    }
}
