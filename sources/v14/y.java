package v14;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f377895d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f377895d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f377895d;
                if (wVar == null) {
                    wVar = new w();
                    this.f377895d = wVar;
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
                return x.f377892a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w.class.getName());
    }
}
