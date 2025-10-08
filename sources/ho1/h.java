package ho1;

import com.tencent.mm.autogen.events.CleanJumpChatEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f263658d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f263658d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f263658d;
                if (gVar == null) {
                    gVar = new g();
                    this.f263658d = gVar;
                }
            }
        }
        return (g) gVar;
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
        return Objects.equals(obj, CleanJumpChatEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g.class.getName());
    }
}
