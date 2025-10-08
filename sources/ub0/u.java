package ub0;

import com.tencent.mm.autogen.events.FinderRedDotEraseEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f371800d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f371800d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f371800d;
                if (tVar == null) {
                    tVar = new t();
                    this.f371800d = tVar;
                }
            }
        }
        return (t) tVar;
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
        return Objects.equals(obj, FinderRedDotEraseEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
