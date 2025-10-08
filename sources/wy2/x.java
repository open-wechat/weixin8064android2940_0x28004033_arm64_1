package wy2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f418149d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f418149d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f418149d;
                if (wVar == null) {
                    wVar = new w();
                    this.f418149d = wVar;
                }
            }
        }
        return (w) wVar;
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
        return Objects.equals(obj, "WCONotify");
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
