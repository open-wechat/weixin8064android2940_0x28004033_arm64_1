package c02;

import com.tencent.mm.autogen.events.DeleteFavoriteEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum c implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f18954d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f18954d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f18954d;
                if (aVar == null) {
                    aVar = new a();
                    this.f18954d = aVar;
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
                return b.f18951a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, DeleteFavoriteEvent.class);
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
