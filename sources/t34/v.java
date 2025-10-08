package t34;

import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f360642d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f360642d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f360642d;
                if (uVar == null) {
                    uVar = new u();
                    this.f360642d = uVar;
                }
            }
        }
        return (u) uVar;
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
        return Objects.equals(obj, TalkRoomServerEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u.class.getName());
    }
}
