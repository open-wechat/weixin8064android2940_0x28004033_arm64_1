package wr;

import com.tencent.mm.autogen.events.ExtCallBizEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416652d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f416652d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f416652d;
                if (pVar == null) {
                    pVar = new p();
                    this.f416652d = pVar;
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
                return q.f416645a;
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
        return Objects.equals(obj, ExtCallBizEvent.class);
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
