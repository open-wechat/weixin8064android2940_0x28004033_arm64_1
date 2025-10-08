package wr;

import com.tencent.mm.autogen.events.AddCardToWXEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416568d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f416568d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f416568d;
                if (dVar == null) {
                    dVar = new d();
                    this.f416568d = dVar;
                }
            }
        }
        return (d) dVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e.f416561a;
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
        return Objects.equals(obj, AddCardToWXEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d.class.getName());
    }
}
