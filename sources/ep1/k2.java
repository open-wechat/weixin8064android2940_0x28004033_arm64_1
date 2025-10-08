package ep1;

import com.tencent.mm.autogen.events.ScanMaterialCodeEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum k2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f222786d = null;

    k2() {
    }

    @Override // zq.q
    public Object get() {
        Object j2Var = this.f222786d;
        if (j2Var == null) {
            synchronized (this) {
                j2Var = this.f222786d;
                if (j2Var == null) {
                    j2Var = new j2();
                    this.f222786d = j2Var;
                }
            }
        }
        return (j2) j2Var;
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
        return Objects.equals(obj, ScanMaterialCodeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j2.class.getName());
    }
}
