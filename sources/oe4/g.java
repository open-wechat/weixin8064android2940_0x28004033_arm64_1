package oe4;

import com.tencent.mm.autogen.events.WCPayStartBalanceFetchEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f319202d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f319202d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f319202d;
                if (fVar == null) {
                    fVar = new f();
                    this.f319202d = fVar;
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
        return Objects.equals(obj, WCPayStartBalanceFetchEvent.class);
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
