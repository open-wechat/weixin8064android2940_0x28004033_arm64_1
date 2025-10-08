package wr;

import com.tencent.mm.autogen.events.HandleScanResultEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416700d = null;

    x3() {
    }

    @Override // zq.q
    public Object get() {
        Object v3Var = this.f416700d;
        if (v3Var == null) {
            synchronized (this) {
                v3Var = this.f416700d;
                if (v3Var == null) {
                    v3Var = new v3();
                    this.f416700d = v3Var;
                }
            }
        }
        return (v3) v3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return w3.f416687a;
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
        return Objects.equals(obj, HandleScanResultEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v3.class.getName());
    }
}
