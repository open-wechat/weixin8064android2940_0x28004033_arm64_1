package ir4;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f272232d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f272232d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f272232d;
                if (gVar == null) {
                    gVar = new g();
                    this.f272232d = gVar;
                }
            }
        }
        return (g) gVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h.f272229a;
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
        return "provider ".concat(g.class.getName());
    }
}
