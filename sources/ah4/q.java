package ah4;

import com.tencent.mm.autogen.events.OnSoterInitializedEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f3568d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f3568d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f3568d;
                if (pVar == null) {
                    pVar = new p();
                    this.f3568d = pVar;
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
        return Objects.equals(obj, OnSoterInitializedEvent.class);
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
