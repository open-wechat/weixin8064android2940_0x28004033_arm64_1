package kj1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f290520d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f290520d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f290520d;
                if (yVar == null) {
                    yVar = new y();
                    this.f290520d = yVar;
                }
            }
        }
        return (y) yVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return d0.f290517a;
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
        return "provider ".concat(y.class.getName());
    }
}
