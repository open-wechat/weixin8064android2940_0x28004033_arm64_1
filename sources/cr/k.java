package cr;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum k implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f205427d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f205427d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f205427d;
                if (iVar == null) {
                    iVar = new i();
                    this.f205427d = iVar;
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
                return j.f205424a;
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
        return "provider ".concat(i.class.getName());
    }
}
