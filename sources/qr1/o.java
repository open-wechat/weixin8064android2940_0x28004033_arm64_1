package qr1;

import java.util.Collections;
import zq.q;

/* loaded from: classes6.dex */
public enum o implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f339318d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object objFa = this.f339318d;
        if (objFa == null) {
            synchronized (this) {
                objFa = this.f339318d;
                if (objFa == null) {
                    objFa = e.fa();
                    this.f339318d = objFa;
                }
            }
        }
        return (e) objFa;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n.f339315a;
            case "creator":
                return e.class;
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
        return "provider ".concat(e.class.getName());
    }
}
