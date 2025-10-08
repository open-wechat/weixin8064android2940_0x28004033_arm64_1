package im1;

import com.tencent.mm.autogen.events.ResetCardRetryCounterEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f270938d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f270938d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f270938d;
                if (sVar == null) {
                    sVar = new s();
                    this.f270938d = sVar;
                }
            }
        }
        return (s) sVar;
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
        return Objects.equals(obj, ResetCardRetryCounterEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s.class.getName());
    }
}
