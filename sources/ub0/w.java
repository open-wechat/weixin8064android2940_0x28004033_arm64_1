package ub0;

import com.tencent.mm.autogen.events.FinderRedDotExpirationEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f371803d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f371803d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f371803d;
                if (vVar == null) {
                    vVar = new v();
                    this.f371803d = vVar;
                }
            }
        }
        return (v) vVar;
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
        return Objects.equals(obj, FinderRedDotExpirationEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v.class.getName());
    }
}
