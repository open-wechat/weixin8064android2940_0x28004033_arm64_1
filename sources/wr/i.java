package wr;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416592d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f416592d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f416592d;
                if (gVar == null) {
                    gVar = new g();
                    this.f416592d = gVar;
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
                return h.f416579a;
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
        return Objects.equals(obj, DynamicConfigUpdatedEvent.class);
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
