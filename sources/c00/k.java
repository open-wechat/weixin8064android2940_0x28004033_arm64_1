package c00;

import com.tencent.mm.autogen.events.CoreNetworkReadyEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum k implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f18941d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f18941d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f18941d;
                if (iVar == null) {
                    iVar = new i();
                    this.f18941d = iVar;
                }
            }
        }
        return (i) iVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return j.f18938a;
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
        return Objects.equals(obj, CoreNetworkReadyEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i.class.getName());
    }
}
