package nr2;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum j implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f313463d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f313463d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f313463d;
                if (iVar == null) {
                    iVar = new i();
                    this.f313463d = iVar;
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
        return Objects.equals(obj, AggressiveCleanCacheEvent.class);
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
