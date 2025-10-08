package m60;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f302755d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f302755d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f302755d;
                if (eVar == null) {
                    eVar = new e();
                    this.f302755d = eVar;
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
                return f.f302752a;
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
        return Objects.equals(obj, CheckResUpdateCacheFileEvent.class);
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
