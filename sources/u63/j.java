package u63;

import com.tencent.mm.autogen.events.SnsGetVideoThumbEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum j implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f370279d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f370279d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f370279d;
                if (iVar == null) {
                    iVar = new i();
                    this.f370279d = iVar;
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
        return Objects.equals(obj, SnsGetVideoThumbEvent.class);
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
