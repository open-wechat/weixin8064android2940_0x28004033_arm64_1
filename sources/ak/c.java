package ak;

import com.tencent.mm.autogen.events.ExtCursorForTimeLineEvent;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum c implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f4016d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f4016d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f4016d;
                if (aVar == null) {
                    aVar = new a();
                    this.f4016d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b.f4010a;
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
        return Objects.equals(obj, ExtCursorForTimeLineEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a.class.getName());
    }
}
