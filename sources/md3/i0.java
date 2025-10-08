package md3;

import com.tencent.mm.autogen.events.OfflineUpdateCardListEvent;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum i0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f304340d = null;

    i0() {
    }

    @Override // zq.q
    public Object get() {
        Object g0Var = this.f304340d;
        if (g0Var == null) {
            synchronized (this) {
                g0Var = this.f304340d;
                if (g0Var == null) {
                    g0Var = new g0();
                    this.f304340d = g0Var;
                }
            }
        }
        return (g0) g0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h0.f304337a;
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
        return Objects.equals(obj, OfflineUpdateCardListEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g0.class.getName());
    }
}
