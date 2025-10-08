package om;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum e implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f320640d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f320640d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f320640d;
                if (dVar == null) {
                    dVar = new d();
                    this.f320640d = dVar;
                }
            }
        }
        return (d) dVar;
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
        return Objects.equals(obj, "NewXmlDisableChatRoomAccessVerifyApplication");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d.class.getName());
    }
}
