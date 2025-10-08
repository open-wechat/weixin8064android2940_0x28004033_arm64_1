package f01;

import com.tencent.mm.autogen.events.UpdateLocalVerifySwitchEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f224789d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f224789d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f224789d;
                if (sVar == null) {
                    sVar = new s();
                    this.f224789d = sVar;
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
                return t.f224786a;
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
        return Objects.equals(obj, UpdateLocalVerifySwitchEvent.class);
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
