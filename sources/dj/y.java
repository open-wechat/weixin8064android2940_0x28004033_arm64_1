package dj;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f211884d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f211884d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f211884d;
                if (wVar == null) {
                    wVar = new w();
                    this.f211884d = wVar;
                }
            }
        }
        return (w) wVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return x.f211881a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w.class.getName());
    }
}
