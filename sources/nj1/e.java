package nj1;

import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum e implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f311851d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f311851d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f311851d;
                if (cVar == null) {
                    cVar = new c();
                    this.f311851d = cVar;
                }
            }
        }
        return (c) cVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d.f311848a;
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
        return Objects.equals(obj, LocalCheckResUpdateCacheFileEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c.class.getName());
    }
}
