package lt;

import com.tencent.mm.autogen.events.ResendVoiceMsgEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f300289d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f300289d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f300289d;
                if (eVar == null) {
                    eVar = new e();
                    this.f300289d = eVar;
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
        return Objects.equals(obj, ResendVoiceMsgEvent.class);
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
