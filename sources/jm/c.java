package jm;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum c implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f280935d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f280935d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f280935d;
                if (bVar == null) {
                    bVar = new b();
                    this.f280935d = bVar;
                }
            }
        }
        return (b) bVar;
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
        return Objects.equals(obj, "link_admin_explain");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b.class.getName());
    }
}
