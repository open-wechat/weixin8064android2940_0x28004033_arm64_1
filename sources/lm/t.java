package lm;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f298736d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f298736d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f298736d;
                if (sVar == null) {
                    sVar = new s();
                    this.f298736d = sVar;
                }
            }
        }
        return (s) sVar;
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
        return Objects.equals(obj, "roomtoolstips");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s.class.getName());
    }
}
