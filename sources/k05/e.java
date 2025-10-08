package k05;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum e implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f285516d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f285516d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f285516d;
                if (cVar == null) {
                    cVar = new c();
                    this.f285516d = cVar;
                }
            }
        }
        return (c) cVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return d.f285513a;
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
        return "provider ".concat(c.class.getName());
    }
}
