package mf0;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f304728d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f304728d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f304728d;
                if (eVar == null) {
                    eVar = new e();
                    this.f304728d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h.f304725a;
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
        return "provider ".concat(e.class.getName());
    }
}
