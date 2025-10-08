package cz1;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f207004d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f207004d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f207004d;
                if (dVar == null) {
                    dVar = new d();
                    this.f207004d = dVar;
                }
            }
        }
        return (d) dVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f.f207001a;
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
        return Objects.equals(obj, CheckResUpdateCacheFileEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d.class.getName());
    }
}
