package im1;

import com.tencent.mm.autogen.events.GotoCardHomePageEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f270935d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f270935d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f270935d;
                if (qVar == null) {
                    qVar = new q();
                    this.f270935d = qVar;
                }
            }
        }
        return (q) qVar;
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
        return Objects.equals(obj, GotoCardHomePageEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q.class.getName());
    }
}
