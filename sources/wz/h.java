package wz;

import com.tencent.mm.autogen.events.UpdateChatRoomSpamStatusEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum h implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f418227d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f418227d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f418227d;
                if (fVar == null) {
                    fVar = new f();
                    this.f418227d = fVar;
                }
            }
        }
        return (f) fVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g.f418224a;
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
        return Objects.equals(obj, UpdateChatRoomSpamStatusEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f.class.getName());
    }
}
