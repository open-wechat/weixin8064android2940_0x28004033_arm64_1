package x35;

import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f419912d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f419912d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f419912d;
                if (zVar == null) {
                    zVar = new z();
                    this.f419912d = zVar;
                }
            }
        }
        return (z) zVar;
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
        return Objects.equals(obj, RevokeNativeMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z.class.getName());
    }
}
