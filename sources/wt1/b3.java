package wt1;

import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417062d = null;

    b3() {
    }

    @Override // zq.q
    public Object get() {
        Object z2Var = this.f417062d;
        if (z2Var == null) {
            synchronized (this) {
                z2Var = this.f417062d;
                if (z2Var == null) {
                    z2Var = new z2();
                    this.f417062d = z2Var;
                }
            }
        }
        return (z2) z2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a3.f417055a;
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
        return Objects.equals(obj, RefreshSmileyPanelEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z2.class.getName());
    }
}
