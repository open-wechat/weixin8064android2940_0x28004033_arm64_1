package jo1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f281614d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f281614d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f281614d;
                if (uVar == null) {
                    uVar = new u();
                    this.f281614d = uVar;
                }
            }
        }
        return (u) uVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return v.f281611a;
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
        return "provider ".concat(u.class.getName());
    }
}
