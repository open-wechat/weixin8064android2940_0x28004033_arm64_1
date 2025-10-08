package fh3;

import com.tencent.mm.autogen.events.ReaderAppOperationEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f229374d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f229374d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f229374d;
                if (tVar == null) {
                    tVar = new t();
                    this.f229374d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u.f229371a;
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
        return Objects.equals(obj, ReaderAppOperationEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
