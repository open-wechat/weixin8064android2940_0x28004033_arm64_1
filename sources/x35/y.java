package x35;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f419957d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f419957d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f419957d;
                if (xVar == null) {
                    xVar = new x();
                    this.f419957d = xVar;
                }
            }
        }
        return (x) xVar;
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
        return Objects.equals(obj, RevokeMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x.class.getName());
    }
}
