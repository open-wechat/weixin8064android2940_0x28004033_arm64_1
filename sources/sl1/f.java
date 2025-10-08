package sl1;

import com.tencent.mm.autogen.events.BypNotifyEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f357203d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f357203d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f357203d;
                if (eVar == null) {
                    eVar = new e();
                    this.f357203d = eVar;
                }
            }
        }
        return (e) eVar;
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
        return Objects.equals(obj, BypNotifyEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e.class.getName());
    }
}
