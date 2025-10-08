package oj;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f320216d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f320216d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f320216d;
                if (pVar == null) {
                    pVar = new p();
                    this.f320216d = pVar;
                }
            }
        }
        return (p) pVar;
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
        return Objects.equals(obj, 8);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p.class.getName());
    }
}
