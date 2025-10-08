package wt1;

import com.tencent.mm.autogen.events.CheckLanguageChangeEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417096d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f417096d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f417096d;
                if (gVar == null) {
                    gVar = new g();
                    this.f417096d = gVar;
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
                return h.f417088a;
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
        return Objects.equals(obj, CheckLanguageChangeEvent.class);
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
