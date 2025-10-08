package gv2;

import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum c implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256392d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f256392d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f256392d;
                if (aVar == null) {
                    aVar = new a();
                    this.f256392d = aVar;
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
                return b.f256389a;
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
        return Objects.equals(obj, DestroyPreloadedWebViewEvent.class);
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
