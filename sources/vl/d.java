package vl;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum d implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f384160d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f384160d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f384160d;
                if (bVar == null) {
                    bVar = new b();
                    this.f384160d = bVar;
                }
            }
        }
        return (b) bVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return c.f384157a;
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
        return "provider ".concat(b.class.getName());
    }
}
