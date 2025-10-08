package nj1;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum b implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f311847d = null;

    b() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f311847d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f311847d;
                if (aVar == null) {
                    aVar = new a();
                    this.f311847d = aVar;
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
        return Objects.equals(obj, CheckResUpdateCacheFileEvent.class);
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
