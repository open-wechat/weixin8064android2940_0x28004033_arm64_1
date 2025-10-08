package qg3;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum k implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f336926d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f336926d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f336926d;
                if (iVar == null) {
                    iVar = new i();
                    this.f336926d = iVar;
                }
            }
        }
        return (i) iVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return j.f336923a;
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
        return "provider ".concat(i.class.getName());
    }
}
