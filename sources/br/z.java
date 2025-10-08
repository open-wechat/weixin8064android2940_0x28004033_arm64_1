package br;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f17481d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f17481d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f17481d;
                if (xVar == null) {
                    xVar = new x();
                    this.f17481d = xVar;
                }
            }
        }
        return (x) xVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return y.f17478a;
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
        return "provider ".concat(x.class.getName());
    }
}
