package cy2;

import com.tencent.mm.autogen.events.ReceiveHoneyPayAppMsgEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes4.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f206839d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f206839d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f206839d;
                if (eVar == null) {
                    eVar = new e();
                    this.f206839d = eVar;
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
                return f.f206836a;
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
        return Objects.equals(obj, ReceiveHoneyPayAppMsgEvent.class);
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
