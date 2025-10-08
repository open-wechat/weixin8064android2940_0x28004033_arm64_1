package jr;

import com.tencent.mm.autogen.events.WeChatFrontBackEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f282395d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f282395d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f282395d;
                if (pVar == null) {
                    pVar = new p();
                    this.f282395d = pVar;
                }
            }
        }
        return (p) pVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return q.f282392a;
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
        return Objects.equals(obj, WeChatFrontBackEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p.class.getName());
    }
}
