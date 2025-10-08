package sl1;

import com.tencent.mm.autogen.events.BypNotifyActionEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f357206d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f357206d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f357206d;
                if (gVar == null) {
                    gVar = new g();
                    this.f357206d = gVar;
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
        return Objects.equals(obj, BypNotifyActionEvent.class);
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
