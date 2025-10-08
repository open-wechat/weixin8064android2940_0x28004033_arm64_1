package jr;

import com.tencent.mm.autogen.events.WeChatTabRedDotEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f282371d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f282371d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f282371d;
                if (gVar == null) {
                    gVar = new g();
                    this.f282371d = gVar;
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
                return h.f282365a;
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
        return Objects.equals(obj, WeChatTabRedDotEvent.class);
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
